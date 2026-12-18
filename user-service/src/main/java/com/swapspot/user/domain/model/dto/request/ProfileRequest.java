package com.swapspot.user.domain.model.dto.request;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ProfileRequest {
    private String displayName;
    private LocalDate dateOfBirth;
    private String imageUrl;
}
