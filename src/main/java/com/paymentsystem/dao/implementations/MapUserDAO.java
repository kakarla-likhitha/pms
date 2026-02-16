package com.paymentsystem.dao.implementations;

import com.paymentsystem.dao.UserDAO;
import com.paymentsystem.models.User;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class MapUserDAO implements UserDAO {

    private final Map<String, User> users = new ConcurrentHashMap<>();

    @Override
    public void save(User user) {
        users.put(user.getUsername(), user);
    }

    @Override
    public User findByUsername(String username) {
        return users.get(username);
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    @Override
    public void update(User user) {
        users.put(user.getUsername(), user);
    }
}

