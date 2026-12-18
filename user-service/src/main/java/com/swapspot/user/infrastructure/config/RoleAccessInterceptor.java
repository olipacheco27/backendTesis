package com.swapspot.user.infrastructure.config;

import com.swapspot.user.infrastructure.adapter.exception.ForbiddenAccessException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Arrays;

@Component
public class RoleAccessInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        if (handler instanceof HandlerMethod handlerMethod) {
            AllowedRoles allowedRoles = handlerMethod.getMethodAnnotation(AllowedRoles.class);
            if (allowedRoles != null) {
                String userRole = (String) request.getAttribute("userRole");
                if (userRole == null || Arrays.stream(allowedRoles.value()).noneMatch(r -> r.equalsIgnoreCase(userRole))) {
                    throw new ForbiddenAccessException("Acceso denegado: rol insuficiente");
                }
            }
        }

        return true;
    }
}
