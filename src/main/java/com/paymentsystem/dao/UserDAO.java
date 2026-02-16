package com.paymentsystem.dao;

import com.paymentsystem.models.User;
import java.util.List;

public interface UserDAO {
    void save(User user);
    User findByUsername(String username);
    List<User> findAll();
    void update(User user);
}

