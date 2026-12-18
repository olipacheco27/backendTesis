package com.swapspot.user.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RoleChange {
    private Role role;
    private LocalDateTime grantedAt;
    private LocalDateTime revokedAt;

    public RoleChange(Role role) {
        this.role = role;
        this.grantedAt =LocalDateTime.now();
    }
}
