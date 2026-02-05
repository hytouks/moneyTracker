package com.project.moneyTracker.modules.account.infrastructure.persistence.mapper;

import com.project.moneyTracker.modules.account.domain.model.Account;
import com.project.moneyTracker.modules.account.infrastructure.persistence.entity.AccountEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AccountPersistenceMapper {
    AccountEntity toEntity(Account domain);
    Account toDomain(AccountEntity entity);
}
