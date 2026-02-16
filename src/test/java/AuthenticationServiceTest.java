package com.paymentsystem.services;

import com.paymentsystem.dao.implementations.MapUserDAO;
import com.paymentsystem.models.User;
import com.paymentsystem.models.enums.Role;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AuthenticationServiceTest {

    private AuthenticationService authService;
    private UserService userService;

    @BeforeEach
    void setup() {
        userService = new UserService(new MapUserDAO());
        userService.registerUser("admin", "admin123", Role.ADMIN);
        authService = new AuthenticationService(userService);
    }

    @Test
    void testSuccessfulLogin() {
        User user = authService.login("admin", "admin123");
        assertNotNull(user);
        assertEquals("admin", user.getUsername());
    }

    @Test
    void testLoginFailsForWrongPassword() {
        User user = authService.login("admin", "wrongpass");
        assertNull(user);
    }

    @Test
    void testLoginFailsForUnknownUser() {
        User user = authService.login("unknown", "abc123");
        assertNull(user);
    }

    @Test
    void testSessionValidation() {
        authService.login("admin", "admin123");
        assertTrue(authService.validateSession("admin"));
    }

    @Test
    void testLogoutRemovesSession() {
        authService.login("admin", "admin123");
        authService.logout("admin");
        assertFalse(authService.validateSession("admin"));
    }
}

