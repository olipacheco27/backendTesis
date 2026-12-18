package com.swapspot.user.domain.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserDto {
    private String username;
    private ProfileDto profile;
    private LocalDateTime registeredAt;
    private Boolean active;
    private Boolean emailVerified;
    private RoleDto activeRole;
}