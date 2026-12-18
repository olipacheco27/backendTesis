package com.swapspot.user.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@AllArgsConstructor
@Getter
@Setter
public class PasswordChangeHistory {
    String password;
    LocalDateTime dateChanged;
}
