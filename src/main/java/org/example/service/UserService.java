package org.example.service;

import org.example.dao.UserDao;
import org.example.entity.Role;
import org.example.entity.User;
import org.example.util.PasswordUtil;

import java.util.Optional;

public class UserService {
    private final UserDao userDao = new UserDao();

    public void createUser(String username, String rawPassword, Role role, String fullName, String email) {
        String hash = PasswordUtil.hash(rawPassword);
        userDao.save(new User(username, hash, role, fullName, email));
    }

    public Optional<User> findByUsername(String username) {
        return userDao.findByUsername(username);
    }

    public Optional<User> findByRole(Role role) {
        return userDao.findByRole(role);
    }
}
