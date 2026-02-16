package com.paymentsystem.services;

import com.paymentsystem.models.User;

import java.util.HashSet;
import java.util.Set;

public class AuthenticationService {

    private final UserService userService;
    private final Set<String> activeSessions = new HashSet<>(); // store logged-in usernames

    public AuthenticationService(UserService userService) {
        this.userService = userService;
    }


    public User login(String username, String password) {
        User user = userService.getUser(username);

        if (user == null) {
            System.out.println("Username not found.");
            return null;
        }

        if (user.getPassword().equals(password)) {
            activeSessions.add(username);
            System.out.println("Login successful. Welcome " + username + " (" + user.getRole() + ")");
            return user;
        } else {
            System.out.println("Incorrect password.");
            return null;
        }
    }

    public void logout(String username) {
        activeSessions.remove(username);
        System.out.println(username + " logged out successfully.");
    }

    public boolean validateSession(String username) {
        return activeSessions.contains(username);
    }
}
