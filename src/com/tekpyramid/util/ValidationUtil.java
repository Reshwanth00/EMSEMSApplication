package com.tekpyramid.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public final class ValidationUtil {

    private static final int MIN_AGE = 18;
    private static final int MAX_AGE = 65;

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter
                    .ofPattern("dd-MM-uuuu")
                    .withResolverStyle(
                            ResolverStyle.STRICT
                    );

    private ValidationUtil() {
    }

    // =========================================================
    // BLANK
    // =========================================================

    public static boolean isBlank(
            String value) {

        return value == null
                || value.trim().isEmpty();
    }

    // =========================================================
    // NAME
    // =========================================================

    public static boolean isValidName(
            String name) {

        if (isBlank(name)) {
            return false;
        }

        return name.matches(
                "[A-Za-z][A-Za-z .'-]*"
        );
    }

    // =========================================================
    // AGE
    // =========================================================

    public static boolean isValidAge(
            int age) {

        return age >= MIN_AGE
                && age <= MAX_AGE;
    }

    // =========================================================
    // EMAIL
    // =========================================================

    public static boolean isValidEmail(
            String email) {

        if (isBlank(email)) {
            return false;
        }

        return email.matches(
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        );
    }

    // =========================================================
    // MOBILE
    // =========================================================

    public static boolean isValidMobile(
            String mobile) {

        if (isBlank(mobile)) {
            return false;
        }

        return mobile.matches(
                "\\d{10}"
        );
    }

    // =========================================================
    // SALARY
    // =========================================================

    public static boolean isValidSalary(
            double salary) {

        return Double.isFinite(salary)
                && salary > 0;
    }

    // =========================================================
    // JOINING DATE
    // =========================================================

    public static boolean isValidJoiningDate(
            String date) {

        if (isBlank(date)) {
            return false;
        }

        try {

            LocalDate joiningDate =
                    LocalDate.parse(
                            date,
                            DATE_FORMATTER
                    );

            return !joiningDate.isAfter(
                    LocalDate.now()
            );

        } catch (DateTimeParseException e) {

            return false;
        }
    }

    // =========================================================
    // EMPLOYEE ID
    // =========================================================

    public static boolean isValidEmployeeId(
            String employeeId) {

        if (isBlank(employeeId)) {
            return false;
        }

        return employeeId
                .trim()
                .matches(
                        "(?i)EMP\\d{3,}"
                );
    }
}