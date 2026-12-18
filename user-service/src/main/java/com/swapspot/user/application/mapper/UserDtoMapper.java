package com.swapspot.user.application.mapper;

import com.swapspot.user.domain.model.User;
import com.swapspot.user.domain.model.dto.RoleDto;
import com.swapspot.user.domain.model.dto.UserDto;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper(componentModel = "spring", uses = { ProfileDtoMapper.class, RoleChangeDtoMapper.class, RoleDtoMapper.class })
public abstract class UserDtoMapper {

    @Autowired
    protected RoleDtoMapper roleDtoMapper;

    public abstract UserDto toDto(User user);

    @AfterMapping
    protected void setActiveRole(@MappingTarget UserDto dto, User user) {
        if (user.retrieveActiveRole() != null) {
            dto.setActiveRole(roleDtoMapper.toDto(user.retrieveActiveRole()));
        }
    }
}
