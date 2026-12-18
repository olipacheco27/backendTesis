package com.swapspot.user.domain.model.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class CategoryCreationRequest {
    String name;
    List<InterestCreationRequest> interests;
}
