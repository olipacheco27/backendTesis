package com.swapspot.user.infrastructure.adapter.mapper;

import com.swapspot.user.domain.model.User;
import com.swapspot.user.infrastructure.adapter.entity.InterestCategoryPerProfile;
import com.swapspot.user.infrastructure.adapter.entity.UserEntity;
import org.mapstruct.*;


@Mapper(componentModel = "spring", uses = {ProfileDboMapper.class, RoleChangeDboMapper.class})
public interface UserDboMapper {

    User toDomain(UserEntity entity);

    @InheritInverseConfiguration
    UserEntity toEntity(User domain);

    @AfterMapping
    default void linkUsuarioToCambios(@MappingTarget UserEntity userEntity) {
        if (userEntity.getRoleChanges() != null) {
            userEntity.getRoleChanges().forEach(cambio -> cambio.setUser(userEntity));
        }
        if (userEntity.getProfile() != null) {
            userEntity.getProfile().setUser(userEntity);
        }
        if (userEntity.getPasswords() != null) {
            userEntity.getPasswords().forEach(passwordChange -> passwordChange.setUser(userEntity));
        }
    }

    @Mapping(target = "uid", ignore = true)
    @Mapping(target = "roleChanges", ignore = true)
    @Mapping(target = "profile", ignore = true)
    void updateEntityFromDomain(User user, @MappingTarget UserEntity entity);

}