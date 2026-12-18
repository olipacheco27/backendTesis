package com.swapspot.user.domain.model;

import com.swapspot.user.infrastructure.adapter.repository.InterestRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class Interest {
    private Integer id;
    private String name;
}
