package com.employee.ui;

import com.employee.model.Employee;
import com.employee.service.EmployeeService;

import java.util.List;
import java.util.Scanner;

public class EmployeeConsoleUI {

    private final EmployeeService service;
    private final Scanner scanner;

    public EmployeeConsoleUI(EmployeeService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }

    public void start() {

        while (true) {

            printMenu();

            int choice = readInt("Enter choice: ");

            try {

                switch (choice) {

                    case 1 -> createEmployee();

                    case 2 -> getEmployee();

                    case 3 -> getAllEmployees();

                    case 4 -> updateEmployee();

                    case 5 -> deleteEmployee();

                    case 6 -> {
                        System.out.println(
                                "Thank you. Goodbye!"
                        );
                        return;
                    }

                    default ->
                            System.out.println(
                                    "Invalid choice."
                            );
                }

            } catch (Exception e) {

                System.out.println(
                        "Error: " + e.getMessage()
                );
            }
        }
    }

    // =========================================================
    // MENU
    // =========================================================

    private void printMenu() {

        System.out.println();
        System.out.println(
                "========================================="
        );
        System.out.println(
                "       EMPLOYEE MANAGEMENT SYSTEM"
        );
        System.out.println(
                "========================================="
        );

        System.out.println("1. Create Employee");
        System.out.println("2. Get Employee By ID");
        System.out.println("3. Get All Employees");
        System.out.println("4. Update Employee");
        System.out.println("5. Delete Employee");
        System.out.println("6. Exit");

        System.out.println(
                "========================================="
        );
    }


    // =========================================================
    // CREATE
    // =========================================================

    private void createEmployee() {

        System.out.println();
        System.out.println("========== CREATE EMPLOYEE ==========");

        Employee employee = new Employee();

        employee.setFirstName(
                readString("First name: ")
        );

        employee.setLastName(
                readString("Last name: ")
        );

        employee.setEmail(
                readString("Email: ")
        );

        employee.setPhoneNumber(
                readString("Phone number: ")
        );

        employee.setAge(
                readInt("Age: ")
        );

        employee.setIdentificationNumber(
                readLong("Identification number: ")
        );

        employee.setExperienceYears(
                readInt("Experience years: ")
        );

        employee.setPerformanceRating(
                readDouble("Performance rating: ")
        );

        employee.setSalary(
                readDouble("Salary: ")
        );

        employee.setBonus(
                readDouble("Bonus: ")
        );

        employee.setGender(
                readChar("Gender (M/F): ")
        );

        employee.setDesignation(
                readString("Designation: ")
        );

        employee.setDepartment(
                readString("Department: ")
        );

        employee.setDepartmentId(
                readInt("Department ID: ")
        );

        employee.setEmploymentType(
                readString("Employment type: ")
        );

        employee.setDateOfBirth(
                java.sql.Date.valueOf(
                        readString("Date of birth (yyyy-mm-dd): ")
                )
        );

        employee.setJoiningDate(
                java.sql.Date.valueOf(
                        readString("Joining date (yyyy-mm-dd): ")
                )
        );

        employee.setAddress(
                readString("Address: ")
        );

        employee.setRemarks(
                readString("Remarks: ")
        );

        employee.setManagerName(
                readString("Manager name: ")
        );

        int employeeId =
                service.createEmployee(employee);

        System.out.println();
        System.out.println(
                "Employee created successfully."
        );

        System.out.println(
                "Employee ID: " + employeeId
        );
    }


    // =========================================================
    // GET SINGLE EMPLOYEE
    // =========================================================

    private void getEmployee() {

        System.out.println();
        System.out.println(
                "========== GET EMPLOYEE =========="
        );

        int employeeId =
                readInt("Enter employee ID: ");

        Employee employee =
                service.getEmployee(employeeId);

        printEmployee(employee);
    }


    // =========================================================
    // GET ALL EMPLOYEES
    // =========================================================

    private void getAllEmployees() {

        System.out.println();
        System.out.println(
                "========== ALL EMPLOYEES =========="
        );

        int page =
                readInt("Enter page number: ");

        int pageSize =
                readInt("Enter page size: ");

        int totalEmployees =
                service.getTotalEmployees();

        if (totalEmployees == 0) {

            System.out.println(
                    "No employees found."
            );

            return;
        }

        int totalPages =
                (int) Math.ceil(
                        (double) totalEmployees / pageSize
                );

        if (page < 1 || page > totalPages) {

            System.out.println(
                    "Invalid page number."
            );

            System.out.println(
                    "Available pages: 1 - "
                            + totalPages
            );

            return;
        }

        List<Employee> employees =
                service.getEmployees(
                        page,
                        pageSize
                );

        System.out.println();
        System.out.println(
                "========================================="
        );

        System.out.println(
                "Page " + page + " of " + totalPages
        );

        System.out.println(
                "========================================="
        );

        System.out.printf(
                "%-5s %-20s %-30s %-15s%n",
                "ID",
                "NAME",
                "EMAIL",
                "SALARY"
        );

        System.out.println(
                "--------------------------------------------------------------"
        );

        for (Employee employee : employees) {

            System.out.printf(
                    "%-5d %-20s %-30s %-15.2f%n",

                    employee.getEmployeeId(),

                    employee.getFirstName()
                            + " "
                            + employee.getLastName(),

                    employee.getEmail(),

                    employee.getSalary()
            );
        }

        System.out.println(
                "========================================="
        );

        System.out.println(
                "Showing "
                        + employees.size()
                        + " employees"
        );

        System.out.println(
                "Total employees: "
                        + totalEmployees
        );
    }


    // =========================================================
    // UPDATE
    // =========================================================

    private void updateEmployee() {

        System.out.println();
        System.out.println(
                "========== UPDATE EMPLOYEE =========="
        );

        int employeeId =
                readInt("Enter employee ID: ");

        // First check whether employee exists
        Employee employee =
                service.getEmployee(employeeId);

        System.out.println();
        System.out.println(
                "Updating: "
                        + employee.getFirstName()
                        + " "
                        + employee.getLastName()
        );

        System.out.println(
                "Enter new values:"
        );

        employee.setFirstName(
                readString("First name: ")
        );

        employee.setLastName(
                readString("Last name: ")
        );

        employee.setEmail(
                readString("Email: ")
        );

        employee.setPhoneNumber(
                readString("Phone number: ")
        );

        employee.setAge(
                readInt("Age: ")
        );

        employee.setExperienceYears(
                readInt("Experience years: ")
        );

        employee.setPerformanceRating(
                readDouble("Performance rating: ")
        );

        employee.setSalary(
                readDouble("Salary: ")
        );

        employee.setBonus(
                readDouble("Bonus: ")
        );

        employee.setDesignation(
                readString("Designation: ")
        );

        employee.setDepartment(
                readString("Department: ")
        );

        employee.setEmploymentType(
                readString("Employment type: ")
        );

        boolean updated =
                service.updateEmployee(employee);

        if (updated) {

            System.out.println(
                    "Employee updated successfully."
            );

        } else {

            System.out.println(
                    "Employee update failed."
            );
        }
    }


    // =========================================================
    // DELETE
    // =========================================================

    private void deleteEmployee() {

        System.out.println();
        System.out.println(
                "========== DELETE EMPLOYEE =========="
        );

        int employeeId =
                readInt("Enter employee ID: ");

        // Confirm before deleting

        String confirmation =
                readString(
                        "Are you sure? (yes/no): "
                );

        if (!confirmation.equalsIgnoreCase("yes")) {

            System.out.println(
                    "Delete cancelled."
            );

            return;
        }

        boolean deleted =
                service.deleteEmployee(employeeId);

        if (deleted) {

            System.out.println(
                    "Employee deleted successfully."
            );

        } else {

            System.out.println(
                    "Employee not found."
            );
        }
    }


    // =========================================================
    // PRINT EMPLOYEE
    // =========================================================

    private void printEmployee(Employee employee) {

        System.out.println();
        System.out.println(
                "========================================="
        );

        System.out.println(
                "Employee ID       : "
                        + employee.getEmployeeId()
        );

        System.out.println(
                "Name              : "
                        + employee.getFirstName()
                        + " "
                        + employee.getLastName()
        );

        System.out.println(
                "Email             : "
                        + employee.getEmail()
        );

        System.out.println(
                "Phone             : "
                        + employee.getPhoneNumber()
        );

        System.out.println(
                "Age               : "
                        + employee.getAge()
        );

        System.out.println(
                "Experience        : "
                        + employee.getExperienceYears()
                        + " years"
        );

        System.out.println(
                "Performance       : "
                        + employee.getPerformanceRating()
        );

        System.out.println(
                "Salary            : "
                        + employee.getSalary()
        );

        System.out.println(
                "Bonus             : "
                        + employee.getBonus()
        );

        System.out.println(
                "Gender            : "
                        + employee.getGender()
        );

        System.out.println(
                "Active            : "
                        + employee.isActive()
        );

        System.out.println(
                "Designation       : "
                        + employee.getDesignation()
        );

        System.out.println(
                "Department        : "
                        + employee.getDepartment()
        );

        System.out.println(
                "Department ID     : "
                        + employee.getDepartmentId()
        );

        System.out.println(
                "Employment Type   : "
                        + employee.getEmploymentType()
        );

        System.out.println(
                "Date of Birth     : "
                        + employee.getDateOfBirth()
        );

        System.out.println(
                "Joining Date      : "
                        + employee.getJoiningDate()
        );

        System.out.println(
                "Address           : "
                        + employee.getAddress()
        );

        System.out.println(
                "Remarks           : "
                        + employee.getRemarks()
        );

        System.out.println(
                "Manager           : "
                        + employee.getManagerName()
        );

        System.out.println(
                "========================================="
        );
    }


    // =========================================================
    // INPUT HELPERS
    // =========================================================

    private int readInt(String message) {

        while (true) {

            System.out.print(message);

            if (scanner.hasNextInt()) {

                int value = scanner.nextInt();

                scanner.nextLine();

                return value;
            }

            System.out.println(
                    "Please enter a valid integer."
            );

            scanner.nextLine();
        }
    }


    private long readLong(String message) {

        while (true) {

            System.out.print(message);

            if (scanner.hasNextLong()) {

                long value = scanner.nextLong();

                scanner.nextLine();

                return value;
            }

            System.out.println(
                    "Please enter a valid number."
            );

            scanner.nextLine();
        }
    }


    private double readDouble(String message) {

        while (true) {

            System.out.print(message);

            if (scanner.hasNextDouble()) {

                double value = scanner.nextDouble();

                scanner.nextLine();

                return value;
            }

            System.out.println(
                    "Please enter a valid decimal number."
            );

            scanner.nextLine();
        }
    }


    private char readChar(String message) {

        while (true) {

            String value =
                    readString(message);

            if (value.length() == 1) {

                return value.charAt(0);
            }

            System.out.println(
                    "Please enter only one character."
            );
        }
    }


    private String readString(String message) {

        System.out.print(message);

        return scanner.nextLine();
    }
}