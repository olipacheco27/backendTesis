package com.swapspot.user.domain.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProfileDto {
    private String displayName;
    private LocalDate dateOfBirth;
    private String imageUrl;
    private List<InterestDto> interests;
    private List<CategoryDto> categories;
}
