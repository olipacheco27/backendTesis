package com.swapspot.user.application.service;

import com.swapspot.user.application.mapper.UserDtoMapper;
import com.swapspot.user.application.mapper.UserRequestMapper;
import com.swapspot.user.application.usecases.UserGenericUC;
import com.swapspot.user.domain.model.Category;
import com.swapspot.user.domain.model.Interest;
import com.swapspot.user.domain.model.Role;
import com.swapspot.user.domain.model.User;
import com.swapspot.user.domain.model.dto.UserDto;
import com.swapspot.user.domain.model.dto.request.InterestCategoryUpdateRequest;
import com.swapspot.user.domain.model.dto.request.UsuarioCreationRequest;
import com.swapspot.user.domain.port.CategoryPersistencePort;
import com.swapspot.user.domain.port.InterestPersistencePort;
import com.swapspot.user.domain.port.RolePersistencePort;
import com.swapspot.user.domain.port.UserPersistencePort;
import com.swapspot.user.infrastructure.adapter.exception.EntityNotFoundException;
import com.swapspot.user.infrastructure.adapter.exception.UserNotFoundException;
import com.swapspot.user.infrastructure.adapter.externalservices.implementations.FirebaseAuthService;
import com.swapspot.user.infrastructure.adapter.externalservices.implementations.ImageHandler;
import com.swapspot.user.infrastructure.adapter.externalservices.interfaces.StorageService;
import com.swapspot.user.utils.Validator;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserGenService implements UserGenericUC {
    private final UserPersistencePort userPersistencePort;
    private final RolePersistencePort rolePersistencePort;
    private final InterestPersistencePort interestPersistencePort;
    private final CategoryPersistencePort categoryPersistencePort;
    private final UserDtoMapper userDtoMapper;
    private final UserRequestMapper userReqMapper;
    private final PasswordEncoder passwordEncoder;
    private final StorageService storageService;

    private final FirebaseAuthService firebaseAuthService;

    @Autowired
    public UserGenService(final UserPersistencePort userPersistencePort,
                          RolePersistencePort rolePersistencePort,
                          InterestPersistencePort interestPersistencePort,
                          CategoryPersistencePort categoryPersistencePort,
                          final UserDtoMapper userDtoMapper,
                          UserRequestMapper userReqMapper,
                          PasswordEncoder passwordEncoder,
                          StorageService firebaseStorageService,
                          FirebaseAuthService firebaseAuthService) {
        this.userPersistencePort = userPersistencePort;
        this.rolePersistencePort = rolePersistencePort;
        this.interestPersistencePort = interestPersistencePort;
        this.categoryPersistencePort = categoryPersistencePort;
        this.userDtoMapper = userDtoMapper;
        this.userReqMapper = userReqMapper;
        this.passwordEncoder = passwordEncoder;
        this.storageService = firebaseStorageService;
        this.firebaseAuthService = firebaseAuthService;
    }

    @Override
    public UserDto create(UsuarioCreationRequest request, String userUID, String userEmail) {
        /*
         *
         * First validate request, then create
         *
         */
        Validator.validateNonNullFields(request); // Validates the fields in order to throw IllegalArgExc if it has to
        Validator.validateLength(request.getProfile().getDisplayName(), 4, 30);
        Validator.validateUsername(request.getUsername());

        User userToCreate = userReqMapper.toDomain(request);
        List<Role> roles = rolePersistencePort.findAll();
        Role roleColeccionistaBase = roles.stream()
                .filter(Role::isColeccionistaBase)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No se encontró un rol COLECCIONISTA BASE"));

        /*
         * Add missing attributes to user and then persist it
         */

        String encodedPassword = passwordEncoder.encode(request.getPassword());
        userToCreate.addPassword(encodedPassword, LocalDateTime.now());
        userToCreate.setUid(userUID);
        userToCreate.setEmail(userEmail);
        userToCreate.addStartingRole(roleColeccionistaBase);

        User userCreated = userPersistencePort.save(userToCreate);
        return userDtoMapper.toDto(userCreated);
    }

    @Override
    public UserDto getById(String id) {
        return userPersistencePort.findById(id)
                .map(userDtoMapper::toDto)
                .orElse(null);
    }

    @Override
    public List<UserDto> getAll() {
        List<User> users = userPersistencePort.findAll();
        return users.stream().map(userDtoMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public void deleteById(String id) {
        userPersistencePort.deleteById(id);
    }

    @Override
    public UserDto update(UsuarioCreationRequest request, Long id) {
        return null;
    }

    @Override
    public boolean existsByUsername(String username) {
        return userPersistencePort.existsByUsername(username);
    }

    @Override
    @Transactional
    public UserDto updateUserInterests(String userId, InterestCategoryUpdateRequest request) {
        // 1. Verificar que el usuario existe
        User user = userPersistencePort.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("Usuario " + userId + " no encontrado"));

        // 2. Procesar categorías
        List<Category> categories = request.getCategoryIds() == null || request.getCategoryIds().isEmpty()
                ? Collections.emptyList()
                : request.getCategoryIds().stream()
                .map(categoryId -> {
                    Category category = categoryPersistencePort.findById(categoryId)
                            .orElseThrow(() -> new EntityNotFoundException(
                                    "Categoría con ID " + categoryId + " no encontrada"));

                    if (!category.getDisplayAsInterest()) {
                        throw new IllegalArgumentException("La categoría con ID " + categoryId + " no está marcada como interés y no puede ser procesada.");
                    }

                    return category;
                })
                .toList();

        // 3. Procesar intereses
        List<Interest> interests = request.getInterestIds() == null || request.getInterestIds().isEmpty()
                ? Collections.emptyList()
                : request.getInterestIds().stream()
                .map(interestId -> interestPersistencePort.findById(interestId)
                        .orElseThrow(() -> new EntityNotFoundException(
                                "Interés con ID " + interestId + " no encontrado")))
                .toList();

        // 4. Actualizar intereses del usuario
        user.updateInterests(categories, interests);

        User userUpdated = userPersistencePort.save(user);

        return userDtoMapper.toDto(userUpdated);
    }

    @Override
    public String updateUserPfp(MultipartFile file, String userUid) {
        // Validar existencia del usuario (nunca manipules si no existe)
        User user = userPersistencePort.findById(userUid)
                .orElseThrow(() -> new UserNotFoundException("Usuario " + userUid + " no encontrado"));

        // Validar imágen
        ImageHandler.validateImage(file);

        // Subir imágen a storage
        String imageUrl = storageService.uploadImage(file);

        // Cambiarle la imágen al usuario y persistirlo
        user.changeProfilePicture(imageUrl);
        userPersistencePort.save(user);

        return imageUrl;
    }

    @Override
    public void verifyUsersEmail(String oobCode, String apiKey) {
        String userUID = firebaseAuthService.verifyEmailAndGetUid(oobCode, apiKey);
        User user = userPersistencePort.findById(userUID)
                .orElseThrow(() -> new UserNotFoundException("Usuario " + userUID + " no encontrado"));
        user.updateEmailStatus(true);
        userPersistencePort.save(user);
    }
}


