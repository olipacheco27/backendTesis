package com.swapspot.user.infrastructure.adapter.repository;

import com.swapspot.user.infrastructure.adapter.entity.InterestEntity;
import com.swapspot.user.infrastructure.adapter.entity.ProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InterestRepository extends JpaRepository<InterestEntity, Integer> {
}
