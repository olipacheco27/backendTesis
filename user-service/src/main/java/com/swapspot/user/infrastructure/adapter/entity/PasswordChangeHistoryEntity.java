package com.swapspot.user.infrastructure.adapter.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "password_changes_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PasswordChangeHistoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, name = "date_changed")
    private LocalDateTime dateChanged;

    @ManyToOne
    @JoinColumn(name = "user_uid", referencedColumnName = "uid", nullable = false, unique = true)
    private UserEntity user;
}
