package com.project.moneyTracker.account.persistence;

import com.project.moneyTracker.modules.account.domain.model.AccountType;
import com.project.moneyTracker.modules.account.infrastructure.persistence.adapter.AccountTypePersistenceAdapter;
import com.project.moneyTracker.modules.account.infrastructure.persistence.entity.AccountTypeEntity;
import com.project.moneyTracker.modules.account.infrastructure.persistence.mapper.AccountTypePersistenceMapper;
import com.project.moneyTracker.modules.account.infrastructure.persistence.repository.SpringDataAccountTypeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountTypePersistenceAdapterTest {

    @Mock
    private SpringDataAccountTypeRepository repository;

    @Mock
    private AccountTypePersistenceMapper mapper;

    @InjectMocks
    private AccountTypePersistenceAdapter adapter;

    @Test
    void findAll_ShouldReturnDomainList() {
        // GIVEN
        AccountTypeEntity entity = new AccountTypeEntity(1, "BANCO");
        AccountType domain = AccountType.builder().id(1).name("BANCO").build();

        when(repository.findAll()).thenReturn(List.of(entity));
        when(mapper.toDomain(entity)).thenReturn(domain);

        // WHEN
        List<AccountType> result = adapter.findAll();

        // THEN
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("BANCO", result.get(0).getName());
        verify(repository, times(1)).findAll();
        verify(mapper, times(1)).toDomain(any());
    }
}
