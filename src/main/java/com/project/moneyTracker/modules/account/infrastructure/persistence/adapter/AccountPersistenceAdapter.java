package com.project.moneyTracker.modules.account.infrastructure.persistence.adapter;

import com.project.moneyTracker.modules.account.application.port.output.AccountPersistencePort;
import com.project.moneyTracker.modules.account.domain.model.Account;
import com.project.moneyTracker.modules.account.infrastructure.persistence.entity.AccountEntity;
import com.project.moneyTracker.modules.account.infrastructure.persistence.mapper.AccountPersistenceMapper;
import com.project.moneyTracker.modules.account.infrastructure.persistence.repository.SpringDataAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class AccountPersistenceAdapter implements AccountPersistencePort {

    private final SpringDataAccountRepository repository;
    private final AccountPersistenceMapper mapper;

    @Override
    public Account save(Account account) {
        AccountEntity entity = mapper.toEntity(account);
        AccountEntity savedEntity = repository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public List<Account> findByUserId(Long userId) {
        return repository.findByUserId(userId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Account> findById(Long id) {
        return repository.findById(id)
                .map(entity -> mapper.toDomain(entity));
    }
}
