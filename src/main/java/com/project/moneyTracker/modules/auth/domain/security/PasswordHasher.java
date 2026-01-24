package com.project.moneyTracker.modules.auth.domain.security;

public interface PasswordHasher {
    String encode(String rawPassword);
}
