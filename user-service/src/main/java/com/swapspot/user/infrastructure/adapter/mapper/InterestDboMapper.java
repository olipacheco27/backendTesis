package com.swapspot.user.infrastructure.adapter.mapper;

import com.swapspot.user.domain.model.Interest;
import com.swapspot.user.infrastructure.adapter.entity.InterestEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface InterestDboMapper {
    Interest toDomain(InterestEntity entity);
    InterestEntity toEntity(Interest interest);
}