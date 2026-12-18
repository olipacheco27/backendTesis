package com.swapspot.user.domain.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RoleChangeDto {
    private RoleDto role;
    private LocalDateTime grantedAt;
    private LocalDateTime revokedAt;
}
