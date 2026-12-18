package com.swapspot.user.domain.port;

import com.swapspot.user.domain.model.Category;
import com.swapspot.user.domain.model.Profile;
import com.swapspot.user.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface CategoryPersistencePort {
    Optional<Category> findById(Integer id);

    Optional<Category> findByName(String name);

    Category save(Category category);

    List<Category> findAll();

    void deleteById(Integer id);
}
