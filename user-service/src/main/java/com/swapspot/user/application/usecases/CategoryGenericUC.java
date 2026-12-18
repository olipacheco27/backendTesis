package com.swapspot.user.application.usecases;

import com.swapspot.user.domain.model.Interest;
import com.swapspot.user.domain.model.dto.CategoryDto;
import com.swapspot.user.domain.model.dto.InterestDto;
import com.swapspot.user.domain.model.dto.request.CategoryCreationRequest;
import com.swapspot.user.infrastructure.adapter.repository.CategoryRepository;

import java.util.List;

public interface CategoryGenericUC{
    CategoryDto create(CategoryCreationRequest categoryCreationRequest);
    CategoryDto getById(Integer id);
    List<CategoryDto> getAll();
    CategoryDto delete(Integer id);
    CategoryDto update(Integer id, String name, List<Interest> interests);
    CategoryDto addInterest(List<Interest> interests);
}
