package com.swapspot.user.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@Getter
@Setter
public class Category {
    private Integer id;
    private Boolean displayAsInterest;
    private String name;
    private List<Interest> interests;
}
