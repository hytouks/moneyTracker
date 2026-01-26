package com.project.moneyTracker.modules.auth.application.service;

import com.project.moneyTracker.modules.auth.application.port.in.LoginUserPort;
import com.project.moneyTracker.modules.auth.application.port.in.dto.LoginUserDTO;
import com.project.moneyTracker.modules.auth.application.port.output.UserPersistencePort;
import com.project.moneyTracker.modules.auth.application.port.output.PasswordHasher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LoginUserService implements LoginUserPort {

    private final UserPersistencePort userPersistencePort;
    private final PasswordHasher passwordHasher;

    @Override
    public boolean login(LoginUserDTO loginUserDTO) {
        return userPersistencePort.findByEmail(loginUserDTO.getEmail())
                .map(user -> passwordHasher.matches(
                        loginUserDTO.getPassword(),
                        user.getPassword()
                ))
                .orElse(false);
    }
}
