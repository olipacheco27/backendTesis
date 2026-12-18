package com.swapspot.user.infrastructure.adapter.mapper;

import com.swapspot.user.domain.model.Role;
import com.swapspot.user.infrastructure.adapter.entity.RoleEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleDboMapper {

    Role toDomain(RoleEntity entity);

    RoleEntity toEntity(Role domain);
}
