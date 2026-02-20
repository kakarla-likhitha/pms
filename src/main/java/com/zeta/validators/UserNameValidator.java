package com.zeta.validators;

public class UserNameValidator {


    public static boolean isValid(String username) {
        if (username == null || username.isEmpty()) {
            return false;
        }
        return username.matches("^[a-zA-Z][a-zA-Z0-9_]*$");
    }
}
