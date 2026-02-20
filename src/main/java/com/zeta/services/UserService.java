
package com.zeta.services;

import com.zeta.dao.UserDAO;
import com.zeta.model.User;
import com.zeta.model.enums.Role;
import com.zeta.validators.PasswordValidator;
import com.zeta.validators.UserNameValidator;

import java.util.List;

public class UserService {

    private final UserDAO userDAO;

    public UserService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }
    public void registerUser(String username, String password, Role role) {
        if (username == null || username.isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty.");
        }

        if (!UserNameValidator.isValid(username)) {
            throw new IllegalArgumentException(
                    "Username must start with a letter and can only contain letters, numbers, or underscores."
            );
        }

        String normalizedUsername = username.toLowerCase();

        if (userDAO.findByUsername(normalizedUsername) != null) {
            throw new IllegalArgumentException("User already exists with username: " + normalizedUsername);
        }

        if (!PasswordValidator.isValid(password)) {
            throw new IllegalArgumentException(
                    "Password must have at least 1 uppercase, 1 lowercase, 1 number, 1 special character, and minimum 8 characters."
            );
        }
        User newUser = new User(normalizedUsername, password, role);
        userDAO.save(newUser);
    }


    public User getUser(String username) {
        if (username == null || username.isEmpty()) {
            return null;
        }
        return userDAO.findByUsername(username.toLowerCase());
    }
    public List<User> getAllUsers() {
        return userDAO.findAll();
    }
    public void changeUserRole(String username, Role newRole) {
        User user = getUser(username);
        if (user == null) {
            throw new IllegalArgumentException("User not found: " + username);
        }

        user.setRole(newRole);
        userDAO.update(user);
    }
}
