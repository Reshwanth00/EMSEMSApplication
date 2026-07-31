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
                    .withResolverStyle(ResolverStyle.STRICT);

    private ValidationUtil() {
    }

    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean isValidName(String name) {

        if (isBlank(name)) {
            return false;
        }

        return name.matches(
                "[A-Za-z][A-Za-z .'-]*"
        );
    }

    public static boolean isValidAge(int age) {
        return age >= MIN_AGE && age <= MAX_AGE;
    }

    public static boolean isValidEmail(String email) {

        if (isBlank(email)) {
            return false;
        }

        return email.matches(
                "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        );
    }

    public static boolean isValidMobile(String mobile) {

        if (isBlank(mobile)) {
            return false;
        }

        return mobile.matches("\\d{10}");
    }

    public static boolean isValidSalary(double salary) {

        return Double.isFinite(salary)
                && salary > 0;
    }

    public static boolean isValidJoiningDate(String date) {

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

    public static boolean isValidEmployeeId(
            String employeeId) {

        if (isBlank(employeeId)) {
            return false;
        }

        return employeeId.matches(
                "(?i)EMP\\d+"
        );
    }
}