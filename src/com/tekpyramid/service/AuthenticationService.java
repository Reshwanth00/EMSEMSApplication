package com.tekpyramid.service;

public interface AuthenticationService {

    boolean authenticate(
            String username,
            String password
    );

    int getMaxLoginAttempts();
}