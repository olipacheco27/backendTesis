package com.swapspot.user.infrastructure.adapter;

import com.swapspot.user.domain.model.Category;
import com.swapspot.user.domain.port.CategoryPersistencePort;
import com.swapspot.user.domain.port.ProfilePersistencePort;
import com.swapspot.user.infrastructure.adapter.entity.CategoryEntity;
import com.swapspot.user.infrastructure.adapter.mapper.CategoryDboMapper;
import com.swapspot.user.infrastructure.adapter.repository.CategoryRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class CategorySpringJpaAdapter implements CategoryPersistencePort {
    private final CategoryRepository categoryRepository;
    private final CategoryDboMapper categoryDboMapper;

    public CategorySpringJpaAdapter(CategoryRepository categoryRepository, CategoryDboMapper categoryDboMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryDboMapper = categoryDboMapper;
    }

    @Override
    public Optional<Category> findById(Integer id) {
        return categoryRepository.findById(id).map(categoryDboMapper::toDomain);
    }

    @Override
    public Optional<Category> findByName(String name) {
        return Optional.empty();
    }

    @Override
    public Category save(Category category) {
        return null;
    }

    @Override
    public List<Category> findAll() {
        List<CategoryEntity> categoryEntities = categoryRepository.findAll();
        return categoryEntities.stream()
                .map(categoryDboMapper::toDomain)
                .toList();
    }

    @Override
    public void deleteById(Integer id) {

    }
}
