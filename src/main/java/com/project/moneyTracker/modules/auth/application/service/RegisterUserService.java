package com.project.moneyTracker.modules.auth.application.service;

import com.project.moneyTracker.modules.auth.application.port.in.dto.RegisterUserDTO;
import com.project.moneyTracker.modules.auth.application.port.in.RegisterUserPort;
import com.project.moneyTracker.modules.auth.domain.model.User;
import com.project.moneyTracker.modules.auth.application.port.output.UserPersistencePort;
import com.project.moneyTracker.modules.auth.application.port.output.PasswordHasher;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterUserService implements RegisterUserPort {

    private final UserPersistencePort userPersistencePort; // Puerto de salida
    private final PasswordHasher passwordHasher; // Puerto de salida (Security)

    @Override
    @Transactional
    public void register(RegisterUserDTO registerUserDTO) {
        if (userPersistencePort.existsByEmail(registerUserDTO.getEmail())) {
            throw new RuntimeException("El email ya se encuentra registrado.");
        }

        // Creamos el objeto de dominio
        User user = User.builder()
                .fullName(registerUserDTO.getFullName())
                .email(registerUserDTO.getEmail())
                .password(registerUserDTO.getPassword())
                .mainCurrency(registerUserDTO.getMainCurrency())
                .build();

        // Encriptamos la password antes de persistir
        String hashedPassword = passwordHasher.encode(user.getPassword());
        user.encryptPassword(hashedPassword);

        userPersistencePort.save(user);
    }
}
