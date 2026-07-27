package com.tekpyramid.ui;

import java.util.Scanner;

import com.tekpyramid.service.AuthenticationService;
import com.tekpyramid.util.ValidationUtil;

public class LoginMenu {

    private final Scanner scanner;
    private final AuthenticationService authenticationService;

    public LoginMenu(
            Scanner scanner,
            AuthenticationService authenticationService) {

        this.scanner = scanner;
        this.authenticationService = authenticationService;
    }

    // =========================================================
    // LOGIN
    // =========================================================

    public boolean show() {

        int attempts = 0;

        int maxAttempts =
                authenticationService.getMaxLoginAttempts();

        while (attempts < maxAttempts) {

            System.out.println("\n========== LOGIN ==========");

            System.out.print("Username: ");
            String username =
                    scanner.nextLine().trim();

            System.out.print("Password: ");
            String password =
                    scanner.nextLine();

            // ==========================================
            // MANDATORY FIELD VALIDATION
            // ==========================================

            if (ValidationUtil.isBlank(username)
                    || ValidationUtil.isBlank(password)) {

                attempts++;

                System.out.println(
                        "Username and password are mandatory."
                );

                displayRemainingAttempts(
                        attempts,
                        maxAttempts
                );

                continue;
            }

            // ==========================================
            // AUTHENTICATION
            // ==========================================

            boolean authenticated =
                    authenticationService.authenticate(
                            username,
                            password
                    );

            if (authenticated) {

                System.out.println(
                        "\nLogin successful."
                );

                System.out.println(
                        "Welcome, " + username + "!"
                );

                return true;
            }

            // ==========================================
            // INVALID CREDENTIALS
            // ==========================================

            attempts++;

            System.out.println(
                    "Invalid username or password."
            );

            displayRemainingAttempts(
                    attempts,
                    maxAttempts
            );
        }

        // ==========================================
        // MAXIMUM ATTEMPTS EXCEEDED
        // ==========================================

        System.out.println(
                "\nMaximum login attempts exceeded."
        );

        return false;
    }

    // =========================================================
    // REMAINING ATTEMPTS
    // =========================================================

    private void displayRemainingAttempts(
            int attempts,
            int maxAttempts) {

        int remaining =
                maxAttempts - attempts;

        if (remaining > 0) {

            System.out.println(
                    "Remaining attempts: " + remaining
            );
        }
    }
}