package com.project.moneyTracker.modules.auth.application.service;

import com.project.moneyTracker.modules.auth.application.port.in.dto.RegisterUserDTO;
import com.project.moneyTracker.modules.auth.application.port.in.RegisterUserPort;
import com.project.moneyTracker.modules.auth.domain.exceptions.UserAlreadyExistsException;
import com.project.moneyTracker.modules.auth.domain.model.User;
import com.project.moneyTracker.modules.auth.application.port.output.UserPersistencePort;
import com.project.moneyTracker.modules.auth.application.port.output.PasswordHasher;
import com.project.moneyTracker.modules.auth.infrastructure.persistence.mapper.UserDomainMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterUserService implements RegisterUserPort {

    private final UserPersistencePort userPersistencePort; // Puerto de salida
    private final PasswordHasher passwordHasher; // Puerto de salida (Security)
    private final UserDomainMapper userDomainMapper;

    @Override
    @Transactional
    public void register(RegisterUserDTO registerUserDTO) {
        if (userPersistencePort.existsByEmail(registerUserDTO.getEmail())) {
            throw new UserAlreadyExistsException(registerUserDTO.getEmail());
        }

        // Creamos el objeto de dominio
        User user = userDomainMapper.toDomain(registerUserDTO);

        // Encriptamos la password antes de persistir
        String hashedPassword = passwordHasher.encode(user.getPassword());
        user.encryptPassword(hashedPassword);

        userPersistencePort.save(user);
    }
}
