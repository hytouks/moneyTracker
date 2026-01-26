package com.project.moneyTracker.modules.auth.infrastructure.persistence.mapper;

import com.project.moneyTracker.modules.auth.application.port.in.dto.RegisterUserDTO;
import com.project.moneyTracker.modules.auth.domain.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserDomainMapper {
    User toDomain(RegisterUserDTO dto);
}
