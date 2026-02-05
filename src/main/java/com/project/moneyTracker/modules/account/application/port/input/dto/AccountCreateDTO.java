package com.project.moneyTracker.modules.account.application.port.input.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountCreateDTO {

    private String name;

    private Long accountTypeId;

    private BigDecimal initialBalance;

    private boolean includeInMainBalance;
}
