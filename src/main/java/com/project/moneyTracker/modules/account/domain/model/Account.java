package com.project.moneyTracker.modules.account.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
public class Account {
    private Long id;
    private Long userId;
    private Long accountTypeId;
    private String name;
    private boolean includeInMainBalance;
    private BigDecimal currentBalance;
    private LocalDateTime lastUpdated;

    public void updateBalance(BigDecimal newAmount) {
        this.currentBalance = newAmount;
        this.lastUpdated = LocalDateTime.now();
    }
}
