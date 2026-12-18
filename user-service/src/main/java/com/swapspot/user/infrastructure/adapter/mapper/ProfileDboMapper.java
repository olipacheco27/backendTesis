package com.swapspot.user.infrastructure.adapter.mapper;

import com.swapspot.user.domain.model.Category;
import com.swapspot.user.domain.model.Interest;
import com.swapspot.user.domain.model.Profile;
import com.swapspot.user.infrastructure.adapter.entity.CategoryEntity;
import com.swapspot.user.infrastructure.adapter.entity.InterestCategoryPerProfile;
import com.swapspot.user.infrastructure.adapter.entity.InterestEntity;
import com.swapspot.user.infrastructure.adapter.entity.ProfileEntity;
import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public abstract class ProfileDboMapper {
    @Autowired
    private InterestDboMapper interestDboMapper;
    @Autowired
    private CategoryDboMapper categoryDboMapper;

    // Mapeo de campos básicos (de entity a dominio)
    @Mapping(target = "interests", ignore = true)
    @Mapping(target = "categories", ignore = true)
    public abstract Profile toDomain(ProfileEntity entity);

    // Mapeo de campos básicos (de dominio a entity)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "displayName", source = "displayName")
    @Mapping(target = "dateOfBirth", source = "dateOfBirth")
    @Mapping(target = "imageUrl", source = "imageUrl")
    @Mapping(target = "interestsCategories", ignore = true)
    public abstract ProfileEntity toEntity(Profile domain);

    // Postprocesamiento: entity ➜ domain (para mapear intereses y categorías)
    @AfterMapping
    protected void mapInterestsAndCategories(ProfileEntity entity, @MappingTarget Profile profile) {
        profile.setCategories(
                entity.getInterestsCategories().stream()
                        .filter(icp -> icp.getCategory() != null)
                        .map(InterestCategoryPerProfile::getCategory)
                        .map(categoryDboMapper::toDomain)
                        .distinct()
                        .collect(Collectors.toList())
        );

        profile.setInterests(
                entity.getInterestsCategories().stream()
                        .filter(icp -> icp.getInterest() != null)
                        .map(InterestCategoryPerProfile::getInterest)
                        .map(interestDboMapper::toDomain)
                        .distinct()
                        .collect(Collectors.toList())
        );
    }

    // Postprocesamiento: domain ➜ entity (para reconstruir interestsCategories)
    @AfterMapping
    protected void mapInterestsCategories(@MappingTarget ProfileEntity entity, Profile profile) {
        if (entity.getInterestsCategories() == null) {
            entity.setInterestsCategories(new ArrayList<>());
        } else {
            entity.getInterestsCategories().clear();
        }

        if (profile.getInterests() != null) {
            for (Interest interest : profile.getInterests()) {
                if (interest != null) {
                    InterestCategoryPerProfile icp = new InterestCategoryPerProfile();
                    icp.setProfile(entity);
                    icp.setInterest(interestDboMapper.toEntity(interest));
                    icp.setCategory(null);
                    entity.getInterestsCategories().add(icp);
                }
            }
        }

        if (profile.getCategories() != null) {
            for (Category category : profile.getCategories()) {
                if (category != null) {
                    InterestCategoryPerProfile icp = new InterestCategoryPerProfile();
                    icp.setProfile(entity);
                    icp.setInterest(null);
                    icp.setCategory(categoryDboMapper.toEntity(category));
                    entity.getInterestsCategories().add(icp);
                }
            }
        }
    }
}
