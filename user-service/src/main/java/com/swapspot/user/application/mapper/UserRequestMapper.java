package com.swapspot.user.application.mapper;

import com.swapspot.user.domain.model.User;
import com.swapspot.user.domain.model.dto.request.UsuarioCreationRequest;
import org.aspectj.apache.bcel.generic.TABLESWITCH;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.time.LocalDateTime;

@Mapper(componentModel = "spring", uses = ProfileRequestMapper.class)
public interface UserRequestMapper {

    @Mapping(target = "registeredAt", expression = "java(java.time.LocalDateTime.now())")
    @Mapping(target = "active", constant = "true")
    @Mapping(target = "passwords", ignore = true)
    @Mapping(target = "roleChanges", ignore = true)
    User toDomain(UsuarioCreationRequest request);
}

