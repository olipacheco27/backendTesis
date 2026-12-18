package com.swapspot.user.application.mapper;

import com.swapspot.user.domain.model.Category;
import com.swapspot.user.domain.model.dto.CategoryDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryDtoMapper {
    Category toDomain(CategoryDto categoryDto);
    CategoryDto toDto(Category category);
}
