package com.project.moneyTracker.modules.account.infrastructure.persistence.mapper;

import com.project.moneyTracker.modules.account.domain.model.AccountType;
import com.project.moneyTracker.modules.account.infrastructure.persistence.entity.AccountEntity;
import com.project.moneyTracker.modules.account.infrastructure.persistence.entity.AccountTypeEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AccountTypePersistenceMapper {
    AccountType toDomain(AccountTypeEntity entity);
}
