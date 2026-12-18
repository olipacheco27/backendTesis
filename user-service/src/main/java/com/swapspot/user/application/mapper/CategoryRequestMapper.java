package com.swapspot.user.application.mapper;

import com.swapspot.user.domain.model.Category;
import com.swapspot.user.domain.model.dto.request.CategoryCreationRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = InterestRequestMapper.class)
public interface CategoryRequestMapper {
    @Mapping(target = "name")
    @Mapping(target = "interests")
    Category toDomain(CategoryCreationRequest request);
}
