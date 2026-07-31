package com.tekpyramid.util;

import java.util.List;
import java.util.Scanner;

public class InputUtil {

    private final Scanner scanner;

    public InputUtil(Scanner scanner) {
        this.scanner = scanner;
    }

    // ================= REQUIRED STRING =================

    public String readRequiredString(String message) {

        while (true) {

            System.out.print(message);

            String value = scanner.nextLine().trim();

            if (!ValidationUtil.isBlank(value)) {
                return value;
            }

            System.out.println(
                    "This field is mandatory. Please enter again."
            );
        }
    }

    // ================= NAME =================

    public String readName(String message) {

        while (true) {

            System.out.print(message);

            String name = scanner.nextLine().trim();

            if (ValidationUtil.isBlank(name)) {

                System.out.println(
                        "Employee name is mandatory. Please enter again."
                );

                continue;
            }

            if (!ValidationUtil.isValidName(name)) {

                System.out.println(
                        "Invalid employee name. Please enter again."
                );

                continue;
            }

            return name;
        }
    }

    // ================= AGE =================

    public int readAge(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            if (ValidationUtil.isBlank(input)) {

                System.out.println(
                        "Age is mandatory. Please enter again."
                );

                continue;
            }

            try {

                int age = Integer.parseInt(input);

                if (!ValidationUtil.isValidAge(age)) {

                    System.out.println(
                            "Age must be between 18 and 65. Please enter again."
                    );

                    continue;
                }

                return age;

            } catch (NumberFormatException e) {

                System.out.println(
                        "Age must be a valid whole number. Please enter again."
                );
            }
        }
    }

    // ================= EMAIL =================

    public String readEmail(String message) {

        while (true) {

            System.out.print(message);

            String email = scanner.nextLine().trim();

            if (ValidationUtil.isBlank(email)) {

                System.out.println(
                        "Email address is mandatory. Please enter again."
                );

                continue;
            }

            if (!ValidationUtil.isValidEmail(email)) {

                System.out.println(
                        "Invalid email address. Please enter again."
                );

                continue;
            }

            return email;
        }
    }

    // ================= MOBILE =================

    public String readMobile(String message) {

        while (true) {

            System.out.print(message);

            String mobile = scanner.nextLine().trim();

            if (ValidationUtil.isBlank(mobile)) {

                System.out.println(
                        "Mobile number is mandatory. Please enter again."
                );

                continue;
            }

            if (!ValidationUtil.isValidMobile(mobile)) {

                System.out.println(
                        "Mobile number must contain exactly 10 digits. Please enter again."
                );

                continue;
            }

            return mobile;
        }
    }

    // ================= SALARY =================

    public double readSalary(String message) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            if (ValidationUtil.isBlank(input)) {

                System.out.println(
                        "Salary is mandatory. Please enter again."
                );

                continue;
            }

            try {

                double salary = Double.parseDouble(input);

                if (!ValidationUtil.isValidSalary(salary)) {

                    System.out.println(
                            "Salary must be greater than 0. Please enter again."
                    );

                    continue;
                }

                return salary;

            } catch (NumberFormatException e) {

                System.out.println(
                        "Salary must be a valid number. Please enter again."
                );
            }
        }
    }

    // ================= JOINING DATE =================

    public String readJoiningDate(String message) {

        while (true) {

            System.out.print(message);

            String date = scanner.nextLine().trim();

            if (ValidationUtil.isBlank(date)) {

                System.out.println(
                        "Joining date is mandatory. Please enter again."
                );

                continue;
            }

            if (!ValidationUtil.isValidJoiningDate(date)) {

                System.out.println(
                        "Invalid joining date. Use dd-MM-yyyy and do not enter a future date."
                );

                continue;
            }

            return date;
        }
    }

    // ================= MENU CHOICE =================

    public int readMenuChoice(
            String message,
            int min,
            int max) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine().trim();

            try {

                int choice = Integer.parseInt(input);

                if (choice < min || choice > max) {

                    System.out.println(
                            "Invalid choice. Please select between "
                                    + min + " and " + max + "."
                    );

                    continue;
                }

                return choice;

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. Please enter a number."
                );
            }
        }
    }

    // ================= MASTER DATA =================
    public String readMasterValue(
            String title,
            List<String> values) {

        System.out.println(
                "\nSelect " + title + ":"
        );

        for (int i = 0; i < values.size(); i++) {

            System.out.println(
                    (i + 1)
                            + ". "
                            + values.get(i)
            );
        }

        int choice =
                readMenuChoice(
                        "Enter choice: ",
                        1,
                        values.size()
                );

        return values.get(choice - 1);
    }
    // ================= CONFIRMATION =================

    public boolean readConfirmation(String message) {

        while (true) {

            System.out.print(message);

            String value = scanner.nextLine().trim();

            if (value.equalsIgnoreCase("Y")) {
                return true;
            }

            if (value.equalsIgnoreCase("N")) {
                return false;
            }

            System.out.println(
                    "Invalid input. Please enter Y or N."
            );
        }
    }
}