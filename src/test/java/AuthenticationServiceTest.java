package com.zeta.services;

import com.zeta.dao.UserDAO;
import com.zeta.model.User;
import com.zeta.model.enums.Role;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AuthenticationServiceTest {

    private AuthenticationService authService;
    private UserService userService;

    @BeforeEach
    void setup() {
        userService = new UserService(new UserDAO());
        userService.registerUser("admin", "a@Ldmin123", Role.ADMIN);
        authService = new AuthenticationService(userService);
    }

    @Test
    void testSuccessfulLogin() {
        User user = authService.login("admin", "a@Ldmin123");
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
        User user = authService.login("unknown", "aA@bc123");
        assertNull(user);
    }

    @Test
    void testSessionValidation() {
        authService.login("admin", "a@Ldmin123");
        assertTrue(authService.validateSession("admin"));
    }

    @Test
    void testLogoutRemovesSession() {
        authService.login("admin", "adm@Nin123");
        authService.logout("admin");
        assertFalse(authService.validateSession("admin"));
    }
}

