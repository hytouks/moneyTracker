package com.project.moneyTracker.modules.auth.infrastructure.web.mapper;

import com.project.moneyTracker.modules.auth.application.port.in.dto.RegisterUserDTO;
import com.project.moneyTracker.modules.auth.infrastructure.web.RegisterBean;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserRegisterMapper {

    RegisterUserDTO toDto(RegisterBean bean);
}