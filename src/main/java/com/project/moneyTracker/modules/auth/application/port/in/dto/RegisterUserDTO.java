package com.project.moneyTracker.modules.auth.application.port.in.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterUserDTO {
    String fullName;
    String email;
    String password;
    String mainCurrency;
}
