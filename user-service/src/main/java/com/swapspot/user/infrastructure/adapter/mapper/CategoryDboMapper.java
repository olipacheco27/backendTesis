package com.swapspot.user.infrastructure.adapter.mapper;

import com.swapspot.user.domain.model.Category;
import com.swapspot.user.infrastructure.adapter.entity.CategoryEntity;
import com.swapspot.user.infrastructure.adapter.entity.UserEntity;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring", uses = InterestDboMapper.class)
public interface CategoryDboMapper {
    Category toDomain(CategoryEntity categoryEntity);
    CategoryEntity toEntity(Category category);

    @AfterMapping
    default void linkCategoryToInterests(@MappingTarget CategoryEntity categoryEntity) {
        if (categoryEntity.getInterests() != null) {
            categoryEntity.getInterests().forEach(interest -> interest.setCategory(categoryEntity));
        }
    }
}
