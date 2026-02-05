package com.project.moneyTracker.modules.account.application.port.output;

import com.project.moneyTracker.modules.account.domain.model.Account;

import java.util.List;
import java.util.Optional;

public interface AccountPersistencePort {
    Account save(Account account);
    List<Account> findByUserId(Long userId);
    Optional<Account> findById(Long id);
}
