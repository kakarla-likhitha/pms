package com.zeta;

import com.zeta.dao.UserDAO;
import com.zeta.model.enums.Role;
import com.zeta.services.AuthenticationService;
import com.zeta.services.UserService;
import com.zeta.model.User;

public class MainApp {
    public static void main(String[] args) {

        UserDAO userDAO = new UserDAO();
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
