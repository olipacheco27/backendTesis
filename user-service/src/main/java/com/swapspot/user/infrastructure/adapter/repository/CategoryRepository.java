package com.swapspot.user.infrastructure.adapter.repository;

import com.swapspot.user.infrastructure.adapter.entity.CategoryEntity;
import com.swapspot.user.infrastructure.adapter.entity.ProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoryRepository extends JpaRepository<CategoryEntity, Integer> {
}
