package com.project.moneyTracker.modules.auth.infrastructure.web.mapper;

import com.project.moneyTracker.modules.auth.application.port.in.dto.LoginUserDTO;
import com.project.moneyTracker.modules.auth.infrastructure.web.LoginBean;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserLoginMapper {

    LoginUserDTO toDto(LoginBean bean);

}
