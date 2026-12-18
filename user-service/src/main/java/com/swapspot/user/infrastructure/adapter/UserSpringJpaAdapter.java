package com.swapspot.user.infrastructure.adapter;

import com.swapspot.user.domain.model.Category;
import com.swapspot.user.domain.model.Interest;
import com.swapspot.user.domain.model.User;
import com.swapspot.user.domain.port.UserPersistencePort;
import com.swapspot.user.infrastructure.adapter.entity.*;
import com.swapspot.user.infrastructure.adapter.mapper.*;
import com.swapspot.user.infrastructure.adapter.repository.CategoryRepository;
import com.swapspot.user.infrastructure.adapter.repository.InterestRepository;
import com.swapspot.user.infrastructure.adapter.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserSpringJpaAdapter implements UserPersistencePort {

    private final UserRepository userRepository;
    private final UserDboMapper usuarioMapper;
    private final CategoryRepository categoryRepository;
    private final InterestRepository interestRepository;


    public UserSpringJpaAdapter(UserRepository userRepository, UserDboMapper usuarioMapper, CategoryRepository categoryRepository, InterestRepository interestRepository) {
        this.userRepository = userRepository;
        this.usuarioMapper = usuarioMapper;
        this.categoryRepository = categoryRepository;
        this.interestRepository = interestRepository;
    }

    @Override
    public Optional<User> findById(String firebaseUUID) {
        Optional<UserEntity> userToReturn = userRepository.findById(firebaseUUID);
        return userToReturn
                .map(usuarioMapper::toDomain);
    }

    @Override
    public List<User> findAll() {
        List<UserEntity> usuarios = userRepository.findAll();
        return usuarios.stream()
                .map(usuarioMapper::toDomain)
                .toList();
    }

    @Override
    @Transactional
    public User save(User user) {
        // 1️⃣ Convertir a entidad completa
        var entity = usuarioMapper.toEntity(user);

        // 2️⃣ Save directo
        var saved = userRepository.save(entity);

        // 3️⃣ Retornar
        return usuarioMapper.toDomain(saved);
    }




    @Override
    @Transactional
    public void deleteById(String fbUID) {
        UserEntity usuario = userRepository.findById(fbUID)
                .orElseThrow(() -> new EntityNotFoundException("Usuario no encontrado"));
        userRepository.delete(usuario);
    }

    @Override
    public boolean existsByUsername(String username) {
        return userRepository.existsByUsername(username);
    }
}
