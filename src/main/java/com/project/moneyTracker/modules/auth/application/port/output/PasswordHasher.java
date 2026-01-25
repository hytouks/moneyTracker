package com.project.moneyTracker.modules.auth.application.port.output;

public interface PasswordHasher {
    String encode(String rawPassword);
    boolean matches(String rawPassword, String encodedPassword);
}
