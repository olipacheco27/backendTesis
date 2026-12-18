package com.swapspot.user.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class User {
    private String uid;
    private String username;
    private Profile profile;
    private List<RoleChange> roleChanges = new ArrayList<>();
    private LocalDateTime registeredAt;
    private boolean active;
    private String email;

    // NOT REQUIRED IF LOGGING THROUGH OTHER METHODS !!!
    private Boolean emailVerified;
    private List<PasswordChangeHistory> passwords = new ArrayList<>();
    // NOT REQUIRED IF LOGGING THROUGH OTHER METHODS !!!

    public void addStartingRole(Role role) {
        this.roleChanges.add(new RoleChange(role));
    }
    public Role retrieveActiveRole() {
        return roleChanges.stream()
                .filter(rc -> rc.getRevokedAt() == null)
                .map(RoleChange::getRole)
                .findFirst()
                .orElse(null);
    }

    public void addPassword(String encodedPassword, LocalDateTime now) {
        this.passwords.add(new PasswordChangeHistory(encodedPassword, now));
    }

    public void updateInterests(List<Category> categories, List<Interest> interests) {
        this.profile.updateInterests(categories, interests);
    }

    public void changeProfilePicture(String imageUrl) {
        this.profile.setImageUrl(imageUrl);
    }

    public void updateEmailStatus(boolean status) {
        this.emailVerified = status;
    }
}
