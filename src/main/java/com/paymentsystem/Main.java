package com.paymentsystem;

import com.paymentsystem.dao.implementations.MapUserDAO;
import com.paymentsystem.models.enums.Role;
import com.paymentsystem.services.AuthenticationService;
import com.paymentsystem.services.UserService;
import com.paymentsystem.models.User;

public class Main{
    public static void main(String[] args) {

        MapUserDAO userDAO = new MapUserDAO();
        UserService userService = new UserService(userDAO);
        AuthenticationService authService = new AuthenticationService(userService);

        userService.registerUser("admin", "admin123", Role.ADMIN);
        userService.registerUser("manager", "manager123", Role.FINANCE_MANAGER);

        User user = authService.login("admin", "admin123");
        if (user != null) {
            System.out.println("Logged in as: " + user.getRole());
        }

        boolean isActive = authService.validateSession("admin");
        System.out.println("Session active: " + isActive);

        authService.logout("admin");
    }
}
