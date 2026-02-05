package com.project.moneyTracker.modules.account.application.service;

import com.project.moneyTracker.modules.account.application.port.input.CreateAccountPort;
import com.project.moneyTracker.modules.account.application.port.input.dto.AccountCreateDTO;
import com.project.moneyTracker.modules.account.application.port.output.AccountPersistencePort;
import com.project.moneyTracker.modules.account.domain.model.Account;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class CreateAccountService implements CreateAccountPort {

    private final AccountPersistencePort accountPersistencePort;

    @Override
    @Transactional
    public void execute(AccountCreateDTO dto, Long userId) {
        Account account = Account.builder()
                .userId(userId)
                .accountTypeId(dto.getAccountTypeId())
                .name(dto.getName())
                .includeInMainBalance(dto.isIncludeInMainBalance())
                .currentBalance(dto.getInitialBalance())
                .lastUpdated(LocalDateTime.now()) // Estampa de tiempo actual
                .build();

        accountPersistencePort.save(account);
    }
}
