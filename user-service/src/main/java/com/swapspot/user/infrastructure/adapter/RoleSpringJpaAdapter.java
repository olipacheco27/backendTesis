package com.swapspot.user.infrastructure.adapter;

import com.swapspot.user.domain.model.Role;
import com.swapspot.user.domain.port.RolePersistencePort;
import com.swapspot.user.infrastructure.adapter.mapper.RoleDboMapper;
import com.swapspot.user.infrastructure.adapter.repository.RoleRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class RoleSpringJpaAdapter implements RolePersistencePort {

    private final RoleRepository roleRepository;
    private final RoleDboMapper rolMapper;

    public RoleSpringJpaAdapter(RoleRepository roleRepository, RoleDboMapper rolMapper) {
        this.roleRepository = roleRepository;
        this.rolMapper = rolMapper;
    }

    @Override
    public Optional<Role> findById(Integer id) {
        return roleRepository.findById(id).map(rolMapper::toDomain);
    }

    @Override
    public Optional<Role> findByNombre(String nombre) {
        return roleRepository.findByName(nombre).map(rolMapper::toDomain);
    }

    @Override
    public List<Role> findAll() {
        return roleRepository.findAll()
                .stream()
                .map(rolMapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Role save(Role role) {
        var entity = rolMapper.toEntity(role);
        var saved = roleRepository.save(entity);
        return rolMapper.toDomain(saved);
    }

    @Override
    public void deleteById(Integer id) {
        roleRepository.deleteById(id);
    }
}
