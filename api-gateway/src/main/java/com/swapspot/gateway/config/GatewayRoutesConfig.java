package com.swapspot.gateway.config;

import com.google.api.Http;
import com.swapspot.gateway.filter.AuthenticationFilter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;

import java.net.URI;

@Configuration
public class GatewayRoutesConfig {

    @Value("${users.service.uri}")
    private String usersServiceUri;

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder, AuthenticationFilter authFilter) {
        return builder.routes()
                .route("users-read-route", r -> r
                        .order(0)
                        .path("/users/username-check/**")
                        .filters(f -> f.prefixPath("/api"))
                        .uri(URI.create(usersServiceUri))
                )
                .route("users-verify-email-route", r -> r
                        .order(0)
                        .path("/users/verify-email")
                        .filters(f -> f.prefixPath("/api"))
                        .uri(URI.create(usersServiceUri))
                )
                .route("users-protected-route", r -> r
                        .order(1)
                        .path("/users/**")
                        .filters(f -> f
                                .filter(authFilter.apply(new AuthenticationFilter.Config()))
                                .prefixPath("/api")
                        )
                        .uri(URI.create(usersServiceUri))
                )
                .route("categories-read-route", r -> r
                        .method(HttpMethod.GET)
                        .and()
                        .path("/categories/**")
                        .filters(f -> f
                                .prefixPath("/api")
                        )
                        .uri(URI.create(usersServiceUri))
                )
                .route("categories-protected-route", r -> r
                        .method(HttpMethod.PUT, HttpMethod.DELETE, HttpMethod.POST, HttpMethod.PATCH)
                        .and()
                        .path("/categories/**")
                        .filters(f -> f
                                .filter(authFilter.apply(new AuthenticationFilter.Config()))
                                .prefixPath("/api")
                        )
                        .uri(URI.create(usersServiceUri))
                )

                .build();
    }
}

