package com.tekpyramid.ui;

import java.util.Collection;
import java.util.Scanner;

import com.tekpyramid.model.Employee;
import com.tekpyramid.service.EmployeeService;
import java.util.List;
import com.tekpyramid.util.InputUtil;
import com.tekpyramid.util.MasterData;
import com.tekpyramid.util.ValidationUtil;

public class EmployeeMenu {

    private final Scanner scanner;
    private final EmployeeService employeeService;
    private final InputUtil inputUtil;

    public EmployeeMenu(
            Scanner scanner,
            EmployeeService employeeService) {

        this.scanner = scanner;
        this.employeeService = employeeService;
        this.inputUtil = new InputUtil(scanner);
    }

    // =========================================================
    // EMPLOYEE MANAGEMENT MENU
    // =========================================================

    public void show() {

        boolean running = true;

        while (running) {

            System.out.println("\n====== EMPLOYEE MANAGEMENT ======");
            System.out.println("1. Register Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. View Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Remove Employee");
            System.out.println("6. Employee Daily Work");
            System.out.println("7. Back to Dashboard");
            System.out.println("=================================");

            int choice = inputUtil.readMenuChoice(
                    "Enter your choice: ",
                    1,
                    7
            );

            switch (choice) {

                case 1:
                    registerEmployee();
                    break;

                case 2:
                    searchEmployee();
                    break;

                case 3:
                    viewAllEmployees();
                    break;

                case 4:
                    updateEmployee();
                    break;

                case 5:
                    removeEmployee();
                    break;

                case 6:
                    showDailyWork();
                    break;

                case 7:
                    running = false;
                    break;
            }
        }
    }

    // =========================================================
    // REGISTER EMPLOYEE
    // =========================================================

    private void registerEmployee() {



        System.out.println(
                "\n========== REGISTER EMPLOYEE =========="
        );

        String name = inputUtil.readName(
                "Employee Name: "
        );

        int age = inputUtil.readAge(
                "Age: "
        );

        String gender = inputUtil.readMasterValue(
                "Gender",
                MasterData.GENDERS
        );

        // ---------------- EMAIL ----------------

        String email;

        while (true) {

            email = inputUtil.readEmail(
                    "Email Address: "
            );

            if (employeeService.emailExists(email)) {

                System.out.println(
                        "This email address is already registered."
                );

                System.out.println(
                        "Please enter another email."
                );

                continue;
            }

            break;
        }

        // ---------------- MOBILE ----------------

        String mobile;

        while (true) {

            mobile = inputUtil.readMobile(
                    "Mobile Number: "
            );

            if (employeeService.mobileExists(mobile)) {

                System.out.println(
                        "This mobile number is already registered."
                );

                System.out.println(
                        "Please enter another mobile number."
                );

                continue;
            }

            break;
        }

        String department = inputUtil.readMasterValue(
                "Department",
                MasterData.DEPARTMENTS
        );

        String employeeType = inputUtil.readMasterValue(
                "Employee Type",
                MasterData.EMPLOYEE_TYPES
        );

        double salary = inputUtil.readSalary(
                "Salary: "
        );

        String joiningDate = inputUtil.readJoiningDate(
                "Joining Date (dd-MM-yyyy): "
        );

        String status = inputUtil.readMasterValue(
                "Employment Status",
                MasterData.STATUSES
        );

        Employee employee =
                employeeService.registerEmployee(
                        name,
                        age,
                        gender,
                        email,
                        mobile,
                        department,
                        employeeType,
                        salary,
                        joiningDate,
                        status
                );

        if (employee != null) {

            System.out.println(
                    "\nEmployee registered successfully."
            );

            System.out.println(
                    "Employee ID: "
                            + employee.getEmployeeId()
            );

        } else {

            System.out.println(
                    "\nEmployee registration failed."
            );
        }
    }

    // =========================================================
    // SEARCH EMPLOYEE
    // =========================================================

    private void searchEmployee() {

        System.out.println(
                "\n========== SEARCH EMPLOYEE =========="
        );

        System.out.println("1. Employee ID");
        System.out.println("2. Employee Name");
        System.out.println("3. Email Address");
        System.out.println("4. Mobile Number");

        int choice = inputUtil.readMenuChoice(
                "Select search criterion: ",
                1,
                4
        );

        switch (choice) {

            case 1: {

                String id = readEmployeeId(
                        "Enter Employee ID: "
                );

                Employee employee =
                        employeeService.findById(id);

                displaySearchResult(employee);

                break;
            }

            case 2: {

                String name = inputUtil.readName(
                        "Enter Employee Name: "
                );

                List<Employee> employees =
                        employeeService.findByName(name);

                if (employees.isEmpty()) {

                    System.out.println(
                            "No matching employee found."
                    );

                    break;
                }

                for (Employee employee : employees) {

                    employee.displayDetails();
                }

                break;
            }

            case 3: {

                String email = inputUtil.readEmail(
                        "Enter Email Address: "
                );

                Employee employee =
                        employeeService.findByEmail(email);

                displaySearchResult(employee);

                break;
            }

            case 4: {

                String mobile = inputUtil.readMobile(
                        "Enter Mobile Number: "
                );

                Employee employee =
                        employeeService.findByMobile(mobile);

                displaySearchResult(employee);

                break;
            }
        }
    }

    private void displaySearchResult(Employee employee) {

        if (employee == null) {

            System.out.println(
                    "No matching employee found."
            );

            return;
        }

        employee.displayDetails();
    }

    // =========================================================
    // VIEW EMPLOYEE
    // =========================================================
    private void viewAllEmployees() {

        Collection<Employee> employees =
                employeeService.getAllEmployees();

        if (employees.isEmpty()) {

            System.out.println(
                    "No employees are currently registered."
            );

            return;
        }

        System.out.println(
                "\n========== ALL EMPLOYEES =========="
        );

        for (Employee employee : employees) {

            employee.displayDetails();
        }
    }
    // =========================================================
    // UPDATE EMPLOYEE
    // =========================================================

    private void updateEmployee() {

        System.out.println(
                "\n========== UPDATE EMPLOYEE =========="
        );

        String id = readEmployeeId(
                "Enter Employee ID to update: "
        );

        Employee employee =
                employeeService.findById(id);

        if (employee == null) {

            System.out.println(
                    "Employee not found for ID: " + id
            );

            return;
        }

        System.out.println(
                "\nCurrent Employee Details:"
        );

        employee.displayDetails();

        boolean updating = true;

        while (updating) {

            System.out.println(
                    "\n========== UPDATE OPTIONS =========="
            );

            System.out.println("1. Email Address");
            System.out.println("2. Mobile Number");
            System.out.println("3. Department");
            System.out.println("4. Salary");
            System.out.println("5. Employment Status");
            System.out.println("6. Finish Update");
            System.out.println("====================================");

            int choice = inputUtil.readMenuChoice(
                    "Select field: ",
                    1,
                    6
            );

            switch (choice) {

                case 1:
                    updateEmail(employee);
                    break;

                case 2:
                    updateMobile(employee);
                    break;

                case 3:
                    updateDepartment(employee);
                    break;

                case 4:
                    updateSalary(employee);
                    break;

                case 5:
                    updateStatus(employee);
                    break;

                case 6:
                    updating = false;

                    System.out.println(
                            "Employee update completed."
                    );

                    break;
            }
        }
    }

    // =========================================================
    // UPDATE EMAIL
    // =========================================================

    private void updateEmail(Employee employee) {

        while (true) {

            String newEmail = inputUtil.readEmail(
                    "New Email Address: "
            );

            Employee existingEmployee =
                    employeeService.findByEmail(newEmail);

            if (existingEmployee != null
                    && existingEmployee != employee) {

                System.out.println(
                        "This email address is already registered "
                                + "with another employee."
                );

                System.out.println(
                        "Please enter another email."
                );

                continue;
            }

            boolean updated =
                    employeeService.updateEmail(
                            employee,
                            newEmail
                    );

            if (updated) {

                System.out.println(
                        "Email updated successfully."
                );

                return;
            }

            System.out.println(
                    "Unable to update email. Please try again."
            );
        }
    }

    // =========================================================
    // UPDATE MOBILE
    // =========================================================

    private void updateMobile(Employee employee) {

        while (true) {

            String newMobile = inputUtil.readMobile(
                    "New Mobile Number: "
            );

            Employee existingEmployee =
                    employeeService.findByMobile(newMobile);

            if (existingEmployee != null
                    && existingEmployee != employee) {

                System.out.println(
                        "This mobile number is already registered "
                                + "with another employee."
                );

                System.out.println(
                        "Please enter another mobile number."
                );

                continue;
            }

            boolean updated =
                    employeeService.updateMobile(
                            employee,
                            newMobile
                    );

            if (updated) {

                System.out.println(
                        "Mobile number updated successfully."
                );

                return;
            }

            System.out.println(
                    "Unable to update mobile number. Please try again."
            );
        }
    }

    // =========================================================
    // UPDATE DEPARTMENT
    // =========================================================

    private void updateDepartment(Employee employee) {

        String newDepartment =
                inputUtil.readMasterValue(
                        "Department",
                        MasterData.DEPARTMENTS
                );

        boolean updated =
                employeeService.updateDepartment(
                        employee,
                        newDepartment
                );

        if (updated) {

            System.out.println(
                    "Department updated successfully."
            );

        } else {

            System.out.println(
                    "Unable to update department."
            );
        }
    }

    // =========================================================
    // UPDATE SALARY
    // =========================================================

    private void updateSalary(Employee employee) {

        double newSalary =
                inputUtil.readSalary(
                        "New Salary: "
                );

        boolean updated =
                employeeService.updateSalary(
                        employee,
                        newSalary
                );

        if (updated) {

            System.out.println(
                    "Salary updated successfully."
            );

        } else {

            System.out.println(
                    "Unable to update salary."
            );
        }
    }

    // =========================================================
    // UPDATE EMPLOYMENT STATUS
    // =========================================================

    private void updateStatus(Employee employee) {

        String newStatus =
                inputUtil.readMasterValue(
                        "Employment Status",
                        MasterData.STATUSES
                );

        boolean updated =
                employeeService.updateStatus(
                        employee,
                        newStatus
                );

        if (updated) {

            System.out.println(
                    "Employment status updated successfully."
            );

        } else {

            System.out.println(
                    "Unable to update employment status."
            );
        }
    }

    // =========================================================
    // REMOVE EMPLOYEE
    // =========================================================

    private void removeEmployee() {

        System.out.println(
                "\n========== REMOVE EMPLOYEE =========="
        );

        String id = readEmployeeId(
                "Enter Employee ID to remove: "
        );

        Employee employee =
                employeeService.findById(id);

        if (employee == null) {

            System.out.println(
                    "Employee not found for ID: " + id
            );

            return;
        }

        System.out.println(
                "\nEmployee selected for removal:"
        );

        employee.displayDetails();

        boolean confirmation =
                inputUtil.readConfirmation(
                        "\nAre you sure you want to remove "
                                + "this employee? (Y/N): "
                );

        if (!confirmation) {

            System.out.println(
                    "Employee removal cancelled."
            );

            return;
        }

        boolean removed =
                employeeService.removeEmployee(id);

        if (removed) {

            System.out.println(
                    "Employee removed successfully."
            );

        } else {

            System.out.println(
                    "Unable to remove employee."
            );
        }
    }

    // =========================================================
    // EMPLOYEE DAILY WORK
    // =========================================================

    private void showDailyWork() {

        System.out.println(
                "\n========== EMPLOYEE DAILY WORK =========="
        );

        String id = readEmployeeId(
                "Enter Employee ID: "
        );

        Employee employee =
                employeeService.findById(id);

        if (employee == null) {

            System.out.println(
                    "Employee not found for ID: " + id
            );

            return;
        }

        System.out.println(
                "\nEmployee: "
                        + employee.getEmployeeName()
                        + " ("
                        + employee.getEmployeeType()
                        + ")"
        );

        employee.performDailyWork();
    }

    // =========================================================
    // EMPLOYEE ID INPUT
    // =========================================================

    private String readEmployeeId(String message) {

        while (true) {

            String employeeId =
                    inputUtil.readRequiredString(message);

            if (ValidationUtil.isValidEmployeeId(employeeId)) {

                return employeeId.toUpperCase();
            }

            System.out.println(
                    "Invalid Employee ID. Expected format: EMP001."
            );
        }
    }
}