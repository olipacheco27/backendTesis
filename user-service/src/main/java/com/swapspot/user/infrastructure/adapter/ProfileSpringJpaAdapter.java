package com.swapspot.user.infrastructure.adapter;

import com.swapspot.user.domain.model.Profile;
import com.swapspot.user.domain.port.ProfilePersistencePort;
import com.swapspot.user.infrastructure.adapter.mapper.ProfileDboMapper;
import com.swapspot.user.infrastructure.adapter.repository.ProfileRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
public class ProfileSpringJpaAdapter implements ProfilePersistencePort {

    private final ProfileRepository profileRepository;
    private final ProfileDboMapper perfilMapper;

    public ProfileSpringJpaAdapter(ProfileRepository profileRepository, ProfileDboMapper perfilMapper) {
        this.profileRepository = profileRepository;
        this.perfilMapper = perfilMapper;
    }

    @Override
    public Optional<Profile> findById(Integer id) {
        return profileRepository.findById(id).map(perfilMapper::toDomain);
    }

//    @Override
//    public Optional<Profile> findByUsername(String username) {
//        return profileRepository.findByUsername(username).map(perfilMapper::toDomain);
//    }

    @Override
    public Optional<Profile> findByUsuarioUid(String usuarioUid) {
        return profileRepository.findByUserUid(usuarioUid).map(perfilMapper::toDomain);
    }

    @Override
    public Profile save(Profile profile) {
        var entity = perfilMapper.toEntity(profile);
        var saved = profileRepository.save(entity);
        return perfilMapper.toDomain(saved);
    }

    @Override
    public void deleteById(Integer id) {
        profileRepository.deleteById(id);
    }
}