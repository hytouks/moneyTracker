package com.project.moneyTracker.modules.auth.application.port.in;

import com.project.moneyTracker.modules.auth.application.port.in.dto.LoginUserDTO;

public interface LoginUserPort {
    boolean login(LoginUserDTO loginUserDTO);
}
