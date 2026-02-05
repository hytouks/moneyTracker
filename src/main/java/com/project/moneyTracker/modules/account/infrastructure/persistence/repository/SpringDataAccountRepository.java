package com.project.moneyTracker.modules.account.infrastructure.persistence.repository;

import com.project.moneyTracker.modules.account.infrastructure.persistence.entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SpringDataAccountRepository extends JpaRepository<AccountEntity, Long> {

    Optional<AccountEntity> findById(Long accountId);
    List<AccountEntity> findByUserId(Long userId);

}
