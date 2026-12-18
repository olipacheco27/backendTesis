package com.swapspot.user.infrastructure.adapter;

import com.swapspot.user.domain.model.Interest;
import com.swapspot.user.domain.port.InterestPersistencePort;
import com.swapspot.user.infrastructure.adapter.mapper.InterestDboMapper;
import com.swapspot.user.infrastructure.adapter.repository.InterestRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class InterestSpringJpaAdapter implements InterestPersistencePort {
    private final InterestDboMapper interestDboMapper;
    private final InterestRepository interestRepository;

    public InterestSpringJpaAdapter(InterestDboMapper interestDboMapper, InterestRepository interestRepository) {
        this.interestDboMapper = interestDboMapper;
        this.interestRepository = interestRepository;
    }

    @Override
    public Optional<Interest> findById(Integer id) {
        return interestRepository.findById(id).map(interestDboMapper::toDomain);
    }
}
