package com.swapspot.user.application.mapper;

import com.swapspot.user.domain.model.Profile;
import com.swapspot.user.domain.model.dto.request.ProfileRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProfileRequestMapper {
    @Mapping(target = "displayName")
    @Mapping(target = "dateOfBirth")
    @Mapping(target = "imageUrl")
    Profile toDomain(ProfileRequest request);
}