package com.project.moneyTracker.account.persistence;

import com.project.moneyTracker.modules.account.domain.model.Account;
import com.project.moneyTracker.modules.account.infrastructure.persistence.adapter.AccountPersistenceAdapter;
import com.project.moneyTracker.modules.account.infrastructure.persistence.entity.AccountEntity;
import com.project.moneyTracker.modules.account.infrastructure.persistence.mapper.AccountPersistenceMapper;
import com.project.moneyTracker.modules.account.infrastructure.persistence.repository.SpringDataAccountRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AccountPersistenceAdapterTest {

    @Mock
    private SpringDataAccountRepository repository;

    @Mock
    private AccountPersistenceMapper mapper;

    @InjectMocks
    private AccountPersistenceAdapter adapter;

    @Test
    void save_ShouldMapAndPersistAccount() {
        // GIVEN
        Account account = Account.builder().name("Ahorros").build();
        AccountEntity entity = new AccountEntity();
        entity.setName("Ahorros");

        AccountEntity savedEntity = new AccountEntity();
        savedEntity.setId(10L);
        savedEntity.setName("Ahorros");

        when(mapper.toEntity(account)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(savedEntity);
        when(mapper.toDomain(savedEntity)).thenReturn(
                Account.builder().id(10L).name("Ahorros").build()
        );

        // WHEN
        Account result = adapter.save(account);

        // THEN
        assertNotNull(result);
        assertEquals(10L, result.getId());
        verify(repository).save(entity);
        verify(mapper).toDomain(savedEntity);
    }
}
