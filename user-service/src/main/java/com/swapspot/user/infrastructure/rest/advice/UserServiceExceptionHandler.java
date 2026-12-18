package com.swapspot.user.infrastructure.rest.advice;

import com.swapspot.user.infrastructure.adapter.exception.ForbiddenAccessException;
import com.swapspot.user.infrastructure.adapter.exception.UserAlreadyExistsException;
import com.swapspot.user.infrastructure.adapter.exception.UserNotFoundException;
import org.postgresql.util.PSQLException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MultipartException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;


@ControllerAdvice
public class UserServiceExceptionHandler {

    // 🔹 Usuario no encontrado
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Object> handleUsuarioNotFound(UserNotFoundException ex) {
        return buildResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    // 🔹 Usuario ya existe
    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<Object> handleUsuarioAlreadyExists(UserAlreadyExistsException ex) {
        return buildResponse(ex.getMessage(), HttpStatus.CONFLICT);
    }

    // 🔹 Violación de integridad de datos (ej. constraint UNIQUE, FK, etc.)
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Object> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
        String message = "Error al insertar: posible violación de restricción (único, foránea, etc.)";
        return buildResponse(message, HttpStatus.BAD_REQUEST);
    }

    // 🔹 Error específico de PostgreSQL
    @ExceptionHandler(PSQLException.class)
    public ResponseEntity<Object> handlePSQLException(PSQLException ex) {
        String message = "Error específico de PostgreSQL: " + ex.getServerErrorMessage().getMessage();
        return buildResponse(message, HttpStatus.BAD_REQUEST);
    }

    // 🔹 Fallback para errores genéricos
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleGenericException(Exception ex) {
        return buildResponse("Error inesperado: " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // 🔹 Cuando el pibe no tiene permisos, fuck them
    @ExceptionHandler(ForbiddenAccessException.class)
    public ResponseEntity<Object> handleForbiddenAccess(ForbiddenAccessException ex) {
        return buildResponse(ex.getMessage(), HttpStatus.FORBIDDEN);
    }

    // 🔹 Para cuando mandan giladas del front
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Object> handleIllegalArgumentException(IllegalArgumentException ex) {
        String message = "Datos inválidos en la solicitud: " + ex.getMessage();
        return buildResponse(message, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MultipartException.class)
    public ResponseEntity<Object> handleMultipart(MultipartException ex) {
        String message = "Error procesando la carga de archivo: " + ex.getMessage();
        return buildResponse(message, HttpStatus.BAD_REQUEST);
    }

    // Método utilitario para armar la respuesta
    private ResponseEntity<Object> buildResponse(String message, HttpStatus status) {
        Map<String, Object> errorBody = new HashMap<>();
        errorBody.put("timestamp", LocalDateTime.now());
        errorBody.put("status", status.value());
        errorBody.put("error", status.getReasonPhrase());
        errorBody.put("message", message);
        return new ResponseEntity<>(errorBody, status);
    }
}

