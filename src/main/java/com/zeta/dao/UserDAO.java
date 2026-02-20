package com.zeta.dao;

import com.zeta.model.User;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;


public class UserDAO {

    private final Map<String, User> users = new ConcurrentHashMap<>();


    public void save(User user) {
        users.put(user.getUsername(), user);
    }


    public User findByUsername(String username) {
        return users.get(username);
    }


    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    public void update(User user) {
        users.put(user.getUsername(), user);
    }

    public void delete(String username) {
        users.remove(username);
    }
}
