package com.project.moneyTracker.modules.account.infrastructure.persistence.repository;

import com.project.moneyTracker.modules.account.infrastructure.persistence.entity.AccountTypeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataAccountTypeRepository extends JpaRepository<AccountTypeEntity,Long> {

}
