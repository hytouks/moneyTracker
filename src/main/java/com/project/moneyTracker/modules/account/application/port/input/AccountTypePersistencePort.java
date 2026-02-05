package com.project.moneyTracker.modules.account.application.port.input;

import com.project.moneyTracker.modules.account.domain.model.AccountType;

import java.util.List;

public interface AccountTypePersistencePort {
    List<AccountType> findAll();
}
