package com.swapspot.user.utils;

import java.util.Objects;

public class PermissionHandler {
    public static boolean doIHavePermission(Roles roleNeeded,String roleToCheck){
        return Objects.equals(roleNeeded.getDisplayName(), roleToCheck);
    }
}
