package org.example.service;

import org.example.entity.User;
import org.example.util.PasswordUtil;

import java.util.Optional;

public class AuthService {
    private final UserService userService = new UserService();

    public Optional<User> authenticate(String username, String password) {
        Optional<User> userOpt = userService.findByUsername(username);
        if (!userOpt.isPresent()) {
            return Optional.empty();
        }
        User user = userOpt.get();
        if (PasswordUtil.matches(password, user.getPasswordHash())) {
            return Optional.of(user);
        }
        return Optional.empty();
    }
}
