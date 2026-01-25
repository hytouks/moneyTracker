package com.project.moneyTracker.modules.auth.application.port.output;

import com.project.moneyTracker.modules.auth.domain.model.User;

import java.util.Optional;

public interface UserPersistencePort {
    User save(User user);
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
