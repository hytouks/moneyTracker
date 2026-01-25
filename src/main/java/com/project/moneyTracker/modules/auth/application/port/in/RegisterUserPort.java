package com.project.moneyTracker.modules.auth.application.port.in;

import com.project.moneyTracker.modules.auth.application.port.in.dto.RegisterUserDTO;

public interface RegisterUserPort {
    void register(RegisterUserDTO registerUserDTO);
}
