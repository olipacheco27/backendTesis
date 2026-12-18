package com.swapspot.user.application.service;

import com.swapspot.user.application.mapper.CategoryDtoMapper;
import com.swapspot.user.application.mapper.CategoryRequestMapper;
import com.swapspot.user.application.usecases.CategoryGenericUC;
import com.swapspot.user.domain.model.Category;
import com.swapspot.user.domain.model.Interest;
import com.swapspot.user.domain.model.dto.CategoryDto;
import com.swapspot.user.domain.model.dto.request.CategoryCreationRequest;
import com.swapspot.user.domain.port.CategoryPersistencePort;
import com.swapspot.user.utils.Validator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryGenService implements CategoryGenericUC {
    private final CategoryPersistencePort categoryPersistencePort;
    private final CategoryRequestMapper categoryRequestMapper;
    private final CategoryDtoMapper categoryDtoMapper;

    @Autowired
    public CategoryGenService(CategoryPersistencePort categoryPersistencePort, CategoryRequestMapper categoryRequestMapper, CategoryDtoMapper categoryDtoMapper) {
        this.categoryPersistencePort = categoryPersistencePort;
        this.categoryRequestMapper = categoryRequestMapper;
        this.categoryDtoMapper = categoryDtoMapper;
    }

    @Override
    public CategoryDto create(CategoryCreationRequest categoryCreationRequest) {
        Validator.validateNonNullFields(categoryCreationRequest);
        Category categoryToCreate = categoryRequestMapper.toDomain(categoryCreationRequest);
        Category categoryCreated = categoryPersistencePort.save(categoryToCreate);
        return categoryDtoMapper.toDto(categoryCreated);
    }

    @Override
    public CategoryDto getById(Integer id) {
        return null;
    }

    @Override
    public List<CategoryDto> getAll() {
        List<Category> categories = categoryPersistencePort.findAll();
        return categories
                .stream()
                .map(categoryDtoMapper::toDto)
                .toList();
    }

    @Override
    public CategoryDto delete(Integer id) {
        return null;
    }

    @Override
    public CategoryDto update(Integer id, String name, List<Interest> interests) {
        return null;
    }

    @Override
    public CategoryDto addInterest(List<Interest> interests) {
        return null;
    }
}
