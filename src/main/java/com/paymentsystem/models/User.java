package com.paymentsystem.models;

import com.paymentsystem.models.enums.Role;
import com.paymentsystem.utils.UserIdGenerator;

public class User {
    private final String id;
    private String username;
    private String password;
    private Role role;

    public User(String username, String passwordHash, Role role) {
        this.id = UserIdGenerator.generateId();
        this.username = username;
        this.password = passwordHash;
        this.role = role;
    }


    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
}
