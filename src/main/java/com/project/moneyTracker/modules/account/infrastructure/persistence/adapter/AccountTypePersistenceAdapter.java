package com.project.moneyTracker.modules.account.infrastructure.persistence.adapter;

import com.project.moneyTracker.modules.account.application.port.input.AccountTypePersistencePort;
import com.project.moneyTracker.modules.account.domain.model.AccountType;
import com.project.moneyTracker.modules.account.infrastructure.persistence.mapper.AccountTypePersistenceMapper;
import com.project.moneyTracker.modules.account.infrastructure.persistence.repository.SpringDataAccountTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class AccountTypePersistenceAdapter implements AccountTypePersistencePort {

    private final SpringDataAccountTypeRepository repository;
    private final AccountTypePersistenceMapper mapper;

    @Override
    public List<AccountType> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}
