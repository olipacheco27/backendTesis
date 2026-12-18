package com.swapspot.user.application.mapper;

import com.swapspot.user.domain.model.Role;
import com.swapspot.user.domain.model.dto.RoleDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleDtoMapper {
    RoleDto toDto(Role role);
    Role toDomain(RoleDto roleDto);
}
