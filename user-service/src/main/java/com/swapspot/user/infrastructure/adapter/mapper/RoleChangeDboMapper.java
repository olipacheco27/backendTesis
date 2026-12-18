package com.swapspot.user.infrastructure.adapter.mapper;

import com.swapspot.user.domain.model.RoleChange;
import com.swapspot.user.infrastructure.adapter.entity.RoleChangeEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring", uses = {RoleDboMapper.class})
public interface RoleChangeDboMapper {

    RoleChange toDomain(RoleChangeEntity entity);

    @InheritInverseConfiguration
    RoleChangeEntity toEntity(RoleChange domain);
}