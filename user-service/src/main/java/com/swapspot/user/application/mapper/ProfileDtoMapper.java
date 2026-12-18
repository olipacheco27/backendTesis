package com.swapspot.user.application.mapper;

import com.swapspot.user.domain.model.Profile;
import com.swapspot.user.domain.model.dto.ProfileDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProfileDtoMapper {
    ProfileDto toDto(Profile profile);
    Profile toDomain(ProfileDto profileDto);
}
