package com.project.moneyTracker.modules.auth.application.port.in.dto;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
public class UserDTO {
    private final Long id;
    private final String fullName;
    private final String email;
    private String password;
    private final String mainCurrency;
}
