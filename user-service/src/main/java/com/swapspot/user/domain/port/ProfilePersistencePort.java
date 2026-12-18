package com.swapspot.user.domain.port;

import com.swapspot.user.domain.model.Profile;

import java.util.Optional;
import java.util.UUID;

public interface ProfilePersistencePort {

    Optional<Profile> findById(Integer id);

    Profile save(Profile profile);

    void deleteById(Integer id);
    Optional<Profile> findByUsuarioUid(String usuarioUuid);
}
