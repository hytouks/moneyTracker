package com.project.moneyTracker.modules.auth.domain.repository;

import com.project.moneyTracker.modules.auth.domain.model.User;

import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
