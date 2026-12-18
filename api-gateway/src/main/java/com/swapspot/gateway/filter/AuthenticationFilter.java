package com.swapspot.gateway.filter;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseToken;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.Map;

@Component
public class AuthenticationFilter extends AbstractGatewayFilterFactory<AuthenticationFilter.Config> {
    @Value("${users.service.uri}")
    private String userServiceUri;

    private final WebClient webClient = WebClient.builder().build();

    public AuthenticationFilter() {
        super(Config.class);
    }

    public static class Config {
        // No config parameters needed
    }

    @Override
    public GatewayFilter apply(Config config) {
        return (exchange, chain) -> {
            // 1️⃣ Leer cookie primero
            String cookieValue = exchange.getRequest().getCookies().getFirst("swapspot_session") != null
                    ? exchange.getRequest().getCookies().getFirst("swapspot_session").getValue()
                    : null;

            // 2️⃣ O leer Authorization si no hay cookie
            String authHeader = exchange.getRequest().getHeaders().getFirst(HttpHeaders.AUTHORIZATION);

            final String jwtToken;
            if (cookieValue != null) {
                jwtToken = cookieValue;
            } else if (authHeader != null && authHeader.startsWith("Bearer ")) {
                jwtToken = authHeader.substring(7);
            } else {
                return onError(exchange, "Missing JWT (cookie o header)", HttpStatus.UNAUTHORIZED);
            }

            // 3️⃣ Validar JWT
            return Mono.fromCallable(() -> FirebaseAuth.getInstance().verifyIdToken(jwtToken, true))
                    .subscribeOn(Schedulers.boundedElastic())
                    .flatMap(decodedToken -> {
                        String uid = decodedToken.getUid();
                        String email = decodedToken.getEmail() != null ? decodedToken.getEmail() : "";
                        Boolean emailVerified = decodedToken.isEmailVerified();

                        return webClient.get()
                                .uri(userServiceUri + "/api/users/" + uid + "/role")
                                .retrieve()
                                .bodyToMono(Map.class)
                                .onErrorReturn(Map.of("name", "BASE"))
                                .flatMap(roleMap -> {
                                    String roleName = (String) roleMap.getOrDefault("name", "BASE");


                                    ServerWebExchange modifiedExchange = exchange.mutate()
                                            .request(builder -> builder
                                                    .headers(headers -> {
                                                        headers.remove(HttpHeaders.AUTHORIZATION);
                                                        headers.add("X-User-UUID", uid);
                                                        headers.add("X-User-Email", email);
                                                        headers.add("X-User-Role", roleName);
                                                        headers.add("X-User-Email-Verified", String.valueOf(emailVerified));
                                                    })
                                            )
                                            .build();

                                    // 4️⃣ Agregar la cookie SOLO si no estaba
                                    if (cookieValue == null) {
                                        ResponseCookie cookie = ResponseCookie.from("swapspot_session", jwtToken)
                                                .httpOnly(true)
                                                .secure(false) // La cookie solo se manda en conexiones HTTPS.
                                                .sameSite("Lax") // Strict para cuando lo tengamos desplegado je
                                                .path("/")
                                                .build();
                                        modifiedExchange.getResponse().addCookie(cookie);
                                    }

                                    return chain.filter(modifiedExchange);
                                });
                    })
                    .onErrorResume(error -> onError(exchange, "Invalid Firebase token: " + error.getMessage(), HttpStatus.UNAUTHORIZED));
        };
    }



    private Mono<Void> onError(ServerWebExchange exchange, String message, HttpStatus status) {
        exchange.getResponse().setStatusCode(status);
        return exchange.getResponse().setComplete();
    }
}
