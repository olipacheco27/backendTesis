package com.swapspot.user.domain.port;

import com.swapspot.user.domain.model.Interest;

import java.util.Optional;

public interface InterestPersistencePort {
    Optional<Interest> findById(Integer id);
}
