package com.zeta.utils;

import com.zeta.model.enums.Role;
import java.util.UUID;

public class UserIdGenerator {

    private UserIdGenerator() {}

    public static String generateId(Role role, String username) {
        String prefix = getPrefixForRole(role);
        char firstLetter = (username != null && !username.isEmpty())
                ? Character.toUpperCase(username.charAt(0))
                : 'X';
        String uniquePart = UUID.randomUUID().toString().substring(0, 8);

        return prefix + firstLetter + "-" + uniquePart;
    }

    private static String getPrefixForRole(Role role) {
        if (role == Role.ADMIN) {
            return "adm";
        }
        if (role == Role.FINANCE_MANAGER) {
            return "fm";
        }
        throw new IllegalArgumentException("Unknown role: " + role);
    }
}
