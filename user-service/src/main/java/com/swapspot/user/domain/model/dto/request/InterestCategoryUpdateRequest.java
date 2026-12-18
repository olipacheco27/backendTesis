package com.swapspot.user.domain.model.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class InterestCategoryUpdateRequest {
    private List<Integer> categoryIds;
    private List<Integer> interestIds;
}



