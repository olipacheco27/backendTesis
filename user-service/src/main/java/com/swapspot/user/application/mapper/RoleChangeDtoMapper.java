package com.swapspot.user.application.mapper;

import com.swapspot.user.domain.model.RoleChange;
import com.swapspot.user.domain.model.dto.RoleChangeDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = { RoleDtoMapper.class })
public interface RoleChangeDtoMapper {
    RoleChangeDto toDto(RoleChange cambio);
    RoleChange toDomain(RoleChangeDto cambioDto);
}
