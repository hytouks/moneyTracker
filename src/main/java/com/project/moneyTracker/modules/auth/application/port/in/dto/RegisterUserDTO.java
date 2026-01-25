package com.project.moneyTracker.modules.auth.application.port.in.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class RegisterUserDTO {
    String fullName;
    String email;
    String password;
    String mainCurrency;
}
