package com.project.moneyTracker.modules.auth.application.port.in;

import com.project.moneyTracker.modules.auth.application.port.in.dto.LoginUserDTO;
import com.project.moneyTracker.modules.auth.application.port.in.dto.UserDTO;

import java.util.Optional;

public interface LoginUserPort {
    Optional<UserDTO> authenticate(String email, String password);
}
