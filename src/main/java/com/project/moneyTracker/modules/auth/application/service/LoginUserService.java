package com.project.moneyTracker.modules.auth.application.service;

import com.project.moneyTracker.modules.auth.application.port.in.LoginUserPort;
import com.project.moneyTracker.modules.auth.application.port.in.dto.LoginUserDTO;
import com.project.moneyTracker.modules.auth.application.port.in.dto.UserDTO;
import com.project.moneyTracker.modules.auth.application.port.output.UserPersistencePort;
import com.project.moneyTracker.modules.auth.application.port.output.PasswordHasher;
import com.project.moneyTracker.modules.auth.infrastructure.persistence.mapper.UserDomainMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LoginUserService implements LoginUserPort {

    private final UserPersistencePort userPersistencePort;
    private final PasswordHasher passwordHasher;
    private final UserDomainMapper userDomainMapper;

    @Override
    public Optional<UserDTO> authenticate(String email, String password) {
        return userPersistencePort.findByEmail(email)
                .filter(user -> passwordHasher.matches(
                        password,
                        user.getPassword()
                ))
                .map(userDomainMapper::toUserDTO);
    }
}
