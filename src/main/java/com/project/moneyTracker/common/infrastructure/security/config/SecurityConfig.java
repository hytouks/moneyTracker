package com.project.moneyTracker.common.infrastructure.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Desactivar CSRF para que los botones de PrimeFaces (POST) funcionen
                .csrf(csrf -> csrf.disable())

                // 2. Configurar permisos de acceso
                .authorizeHttpRequests(auth -> auth
                        // Permitir acceso a los recursos de PrimeFaces (iconos, temas, js)
                        .requestMatchers("/jakarta.faces.resource/**").permitAll()
                        // Permitir tu página de registro
                        .requestMatchers("/pages/auth/**", "/register.xhtml").permitAll()
                        // El resto requiere autenticación (más adelante configuraremos el login)
                        .anyRequest().authenticated()
                )

                // 3. Permitir que JSF use frames si fuera necesario (opcional)
                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
