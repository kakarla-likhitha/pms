package com.zeta.model;

import com.zeta.model.enums.Role;
import com.zeta.services.utils.UserIdGenerator;

public class User {
    private final String id;
    private String username;
    private String password;
    private Role role;

    public User(String username, String passwordHash, Role role) {
        this.id = UserIdGenerator.generateId(role,username);
        this.username = username;
        this.password = passwordHash;
        this.role = role;
        System.out.println(id);
    }


    public String getId() { return id; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
}
