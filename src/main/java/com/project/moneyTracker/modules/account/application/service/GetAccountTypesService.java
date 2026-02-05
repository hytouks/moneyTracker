package com.project.moneyTracker.modules.account.application.service;

import com.project.moneyTracker.modules.account.application.port.input.AccountTypePersistencePort;
import com.project.moneyTracker.modules.account.application.port.input.GetAccountTypesPort;
import com.project.moneyTracker.modules.account.domain.model.AccountType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAccountTypesService implements GetAccountTypesPort {

    private final AccountTypePersistencePort accountTypePersistencePort;

    @Override
    public List<AccountType> findAll() {
        return accountTypePersistencePort.findAll();
    }
}
