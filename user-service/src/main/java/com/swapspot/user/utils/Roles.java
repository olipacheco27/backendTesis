package com.swapspot.user.utils;

public enum Roles {
    ADMIN("ADMIN"),
    COLECCIONISTA_BASE("COLECCIONISTA BASE"); // Note the semicolon after constants

    private final String displayName;

    // Constructor
    Roles(String displayName) {
        this.displayName = displayName;
    }

    // Getter for the display name
    public String getDisplayName() {
        return displayName;
    }
}