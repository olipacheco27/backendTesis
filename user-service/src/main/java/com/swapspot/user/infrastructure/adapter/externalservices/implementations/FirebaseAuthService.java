package com.swapspot.user.infrastructure.adapter.externalservices.implementations;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.UserRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.Map;

@Service
public class FirebaseAuthService {
    private final WebClient webClient;

    public FirebaseAuthService() {
        this.webClient = WebClient.create("https://identitytoolkit.googleapis.com");
    }

    public String verifyEmailAndGetUid(String oobCode, String apiKey) {
        String url = "/v1/accounts:update?key=" + apiKey;
        Map<String, String> body = Map.of("oobCode", oobCode);

        try {
            // Llamada al endpoint REST de Firebase
            Map response = webClient.post()
                    .uri(url)
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            System.out.println(response);

            String email = (String) response.get("email");
            if (email == null) throw new RuntimeException("Email no encontrado en la respuesta");

            // Buscar el UID usando el Admin SDK
            UserRecord user = FirebaseAuth.getInstance().getUserByEmail(email);
            return user.getUid();

        } catch (WebClientResponseException ex) {
            // Parsear el body de error para ver el mensaje de Firebase
            String errorMessage = "Enlace inválido o expirado.";
            try {
                Map errorResponse = new ObjectMapper().readValue(ex.getResponseBodyAsString(), Map.class);
                if (errorResponse.containsKey("error")) {
                    Map error = (Map) errorResponse.get("error");
                    String code = (String) error.get("message");
                    switch (code) {
                        case "EXPIRED_OOB_CODE":
                            errorMessage = "El enlace de verificación expiró. Solicitá uno nuevo.";
                            break;
                        case "INVALID_OOB_CODE":
                            errorMessage = "El enlace de verificación no es válido o ya fue usado.";
                            break;
                        case "EMAIL_NOT_FOUND":
                            errorMessage = "No se encontró un usuario con ese email.";
                            break;
                        case "USER_DISABLED":
                            errorMessage = "El usuario está deshabilitado.";
                            break;
                        // Firebase no responde "ALREADY_VERIFIED", pero INVALID_OOB_CODE aparece si ya fue usado.
                        default:
                            errorMessage = "Error en la verificación: " + code;
                            break;
                    }
                }
            } catch (Exception parseEx) {
                // Ignore parsing, fallback errorMessage
            }
            throw new IllegalArgumentException(errorMessage);
        } catch (FirebaseAuthException e) {
            throw new RuntimeException("No se pudo buscar el usuario en Firebase.", e);
        } catch (Exception e) {
            throw new RuntimeException("Error inesperado al verificar el email.", e);
        }
    }
}
