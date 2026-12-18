package com.swapspot.user.domain.port;

import com.swapspot.user.domain.model.Role;

import java.util.List;
import java.util.Optional;

public interface RolePersistencePort {

    Optional<Role> findById(Integer id);

    Optional<Role> findByNombre(String nombre);

    List<Role> findAll();

    Role save(Role role);

    void deleteById(Integer id);
}