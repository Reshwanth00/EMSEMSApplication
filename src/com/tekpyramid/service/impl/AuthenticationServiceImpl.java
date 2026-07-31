package com.tekpyramid.service.impl;

import com.tekpyramid.model.User;
import com.tekpyramid.service.AuthenticationService;

public class AuthenticationServiceImpl
        implements AuthenticationService {

    private static final int MAX_LOGIN_ATTEMPTS = 3;

    private final User defaultUser;

    public AuthenticationServiceImpl() {

        defaultUser =
                new User(
                        "admin",
                        "admin123"
                );
    }

    @Override
    public boolean authenticate(
            String username,
            String password) {

        if (username == null
                || password == null) {

            return false;
        }

        return defaultUser
                .getUsername()
                .equals(username)

                && defaultUser
                .matchesPassword(password);
    }

    @Override
    public int getMaxLoginAttempts() {

        return MAX_LOGIN_ATTEMPTS;
    }
}