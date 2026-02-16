package com.paymentsystem;
import com.paymentsystem.dao.implementations.MapUserDAO;
import com.paymentsystem.models.User;
import com.paymentsystem.models.enums.Role;
import com.paymentsystem.services.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

class UserServiceTest {

    private UserService userService;

    @BeforeEach
    void setup() {
        userService = new UserService(new MapUserDAO());
    }

    @Test
    void testRegisterUser() {
        userService.registerUser("alice", "pass123", Role.ADMIN);
        User user = userService.getUser("alice");
        Assertions.assertNotNull(user);
        Assertions.assertEquals(Role.ADMIN, user.getRole());
    }

    @Test
    void testDuplicateRegistrationThrowsError() {
        userService.registerUser("bob", "bob123", Role.FINANCE_MANAGER);
        Assertions.assertThrows(IllegalArgumentException.class, () ->
                userService.registerUser("bob", "bob456", Role.ADMIN));
    }

    @Test
    void testGetAllUsers() {
        userService.registerUser("alice", "pass123", Role.ADMIN);
        userService.registerUser("bob", "pass456", Role.FINANCE_MANAGER);
        List<User> users = userService.getAllUsers();
        Assertions.assertEquals(2, users.size());
    }

    @Test
    void testChangeUserRole() {
        userService.registerUser("bob", "bob123", Role.FINANCE_MANAGER);
        userService.changeUserRole("bob", Role.FINANCE_MANAGER);
        Assertions.assertEquals(Role.FINANCE_MANAGER, userService.getUser("bob").getRole());
    }
}
