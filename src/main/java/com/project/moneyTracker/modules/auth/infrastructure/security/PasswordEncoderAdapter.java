package com.project.moneyTracker.modules.auth.infrastructure.security;

import com.project.moneyTracker.modules.auth.application.port.output.PasswordHasher;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PasswordEncoderAdapter implements PasswordHasher {

    private final PasswordEncoder passwordEncoder;

    @Override
    public String encode(String rawPassword) {
        return passwordEncoder.encode(rawPassword);
    }

    @Override
    public boolean matches(String rawPassword, String encodedPassword) {
        // Importante: rawPassword es lo que viene del login (texto plano)
        // encodedPassword es lo que traemos de la base de datos (el hash)
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }
}
