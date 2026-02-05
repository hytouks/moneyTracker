package com.project.moneyTracker.modules.account.application.port.input;

import com.project.moneyTracker.modules.account.application.port.input.dto.AccountCreateDTO;

public interface CreateAccountPort {
    void execute(AccountCreateDTO dto, Long userId);
}
