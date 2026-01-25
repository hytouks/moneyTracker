package com.project.moneyTracker.modules.auth.application.port.in;

import com.project.moneyTracker.modules.auth.application.port.in.dto.LoginDTO;

public interface LoginUserPort {
    boolean login(LoginDTO loginDTO);
}
