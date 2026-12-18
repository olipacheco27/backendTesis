package com.swapspot.user.domain.port;


import com.swapspot.user.domain.model.Category;
import com.swapspot.user.domain.model.Interest;
import com.swapspot.user.domain.model.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserPersistencePort {

    Optional<User> findById(String fbUID);

    List<User> findAll();

    User save(User user);

    void deleteById(String uuid);

    boolean existsByUsername(String username);
}
