package com.paymentsystem.services;

import com.paymentsystem.dao.UserDAO;
import com.paymentsystem.models.User;
import com.paymentsystem.models.enums.Role;

import java.util.List;

public class UserService {

    private final UserDAO userDAO;

    public UserService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }


    public void registerUser(String username, String password, Role role) {
        User existing = userDAO.findByUsername(username);
        if (existing != null) {
            throw new IllegalArgumentException("User already exists with username: " + username);
        }
        User newUser = new User(username, password, role);
        userDAO.save(newUser);
    }

    public User getUser(String username) {
        return userDAO.findByUsername(username);
    }

    public List<User> getAllUsers() {
        return userDAO.findAll();
    }

    public void changeUserRole(String username, Role newRole) {
        User user = userDAO.findByUsername(username);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + username);
        }
        user.setRole(newRole);
        userDAO.update(user);
    }
}
