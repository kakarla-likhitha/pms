package com.paymentsystem.utils;

import java.util.UUID;

public class UserIdGenerator {

    public static String generateId() {
        return UUID.randomUUID().toString();
    }
}

