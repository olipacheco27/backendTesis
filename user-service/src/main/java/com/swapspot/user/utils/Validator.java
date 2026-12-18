package com.swapspot.user.utils;

import com.swapspot.user.infrastructure.adapter.exception.ForbiddenAccessException;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Objects;

public class Validator {

    private static final String USERNAME_REGEX = "^[a-z0-9_]{6,16}$";

    public static void validateNonNullFields(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("El objeto es null");
        }

        Class<?> clazz = obj.getClass();
        // Traverse class hierarchy to include superclass fields
        while (clazz != null) {
            for (Field field : clazz.getDeclaredFields()) {
                // Skip static fields
                if (Modifier.isStatic(field.getModifiers())) {
                    continue;
                }
                field.setAccessible(true);
                try {
                    if (field.get(obj) == null) {
                        throw new IllegalArgumentException("El campo '" + field.getName() + "' es null");
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException("Error al acceder al campo: " + field.getName(), e);
                }
            }
            clazz = clazz.getSuperclass(); // Move to superclass
        }
    }

    public static void validateLength(String stringToValidate, int minLength, int maxLength){
        int stringLength = stringToValidate.length();
        if(minLength < stringLength && stringLength < maxLength){
            return;
        }
        throw new IllegalArgumentException("Largo de campo inválido");
    }

    public static void validateUsername(String username) {
        if(username.matches(USERNAME_REGEX)){
            return;
        };
        throw new IllegalArgumentException("Username no válido");
    }

    public static void validateUser(String id, String fbUID) {
        if(Objects.equals(id, fbUID)){
            return;
        }
        else{
            throw new ForbiddenAccessException("No tienes permisos sobre este recurso");
        }
    }
}