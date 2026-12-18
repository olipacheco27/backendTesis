package com.swapspot.user.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .anyRequest().permitAll() // Allow ALL requests without authentication
                )
                .csrf(csrf -> csrf.disable()) // Disable CSRF
                .headers(headers -> headers.disable()) // Disable ALL security headers (including frameOptions)
                .formLogin(form -> form.disable()) // Disable form-based login
                .httpBasic(httpBasic -> httpBasic.disable()) // Disable HTTP Basic authentication
                .logout(logout -> logout.disable()); // Disable logout handling

        return http.build();
    }
}