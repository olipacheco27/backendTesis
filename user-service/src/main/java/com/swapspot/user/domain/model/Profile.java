package com.swapspot.user.domain.model;

import com.swapspot.user.infrastructure.adapter.entity.CategoryEntity;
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
public class Profile {
    private Integer id;
    private String displayName;
    private String imageUrl;
    private LocalDate dateOfBirth;
    private List<Interest> interests;
    private List<Category> categories;

    public void updateInterests(List<Category> categories, List<Interest> interests) {
        this.interests = interests;
        this.categories = categories;
    }
}
