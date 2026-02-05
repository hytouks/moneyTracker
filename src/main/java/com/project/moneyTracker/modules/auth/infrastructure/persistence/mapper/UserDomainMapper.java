package com.project.moneyTracker.modules.auth.infrastructure.persistence.mapper;

import com.project.moneyTracker.modules.auth.application.port.in.dto.LoginUserDTO;
import com.project.moneyTracker.modules.auth.application.port.in.dto.RegisterUserDTO;
import com.project.moneyTracker.modules.auth.application.port.in.dto.UserDTO;
import com.project.moneyTracker.modules.auth.domain.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserDomainMapper {
    @Mapping(target = "id", ignore = true)
    User toDomain(RegisterUserDTO dto);
    UserDTO toUserDTO(User user);
}
