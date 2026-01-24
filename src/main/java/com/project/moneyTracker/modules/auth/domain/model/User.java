package com.project.moneyTracker.modules.auth.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class User {
    private final Long id;
    private final String fullName;
    private final String email;
    private String password;
    private final String mainCurrency;

    public void encryptPassword(String encodedPassword) {
        this.password = encodedPassword;
    }
}
