package com.swapspot.user.infrastructure.adapter.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "interests_per_profile")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InterestCategoryPerProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profile_id", nullable = false)
    private ProfileEntity profile;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "interest_id")
    private InterestEntity interest;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_interest_id")
    private CategoryEntity category;

    @PrePersist
    @PreUpdate
    private void validateXor() {
        if ((interest == null && category == null) || (interest != null && category != null)) {
            throw new IllegalStateException("Either interest or category must be set, but not both.");
        }
    }
}

