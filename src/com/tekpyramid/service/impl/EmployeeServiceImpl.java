package com.tekpyramid.service.impl;

import com.tekpyramid.model.Developer;
import com.tekpyramid.model.Employee;
import com.tekpyramid.model.HRExecutive;
import com.tekpyramid.model.Manager;
import com.tekpyramid.model.Tester;
import com.tekpyramid.service.EmployeeService;
import com.tekpyramid.util.MasterData;
import com.tekpyramid.util.ValidationUtil;

public class EmployeeServiceImpl implements EmployeeService {

    private static final int MAX_EMPLOYEES = 100;

    private final Employee[] employees;

    private int employeeCount;
    private int nextEmployeeNumber;

    public EmployeeServiceImpl() {

        employees = new Employee[MAX_EMPLOYEES];

        employeeCount = 0;
        nextEmployeeNumber = 1;
    }

    // =========================================================
    // STORAGE
    // =========================================================

    @Override
    public boolean isStorageFull() {

        return employeeCount >= employees.length;
    }

    @Override
    public int getEmployeeCount() {

        return employeeCount;
    }

    // =========================================================
    // EMPLOYEE ID GENERATION
    // =========================================================

    private String generateEmployeeId() {

        return String.format(
                "EMP%03d",
                nextEmployeeNumber
        );
    }

    // =========================================================
    // REGISTER EMPLOYEE
    // =========================================================

    @Override
    public Employee registerEmployee(
            String name,
            int age,
            String gender,
            String email,
            String mobile,
            String department,
            String employeeType,
            double salary,
            String joiningDate,
            String status) {

        if (isStorageFull()) {
            return null;
        }

        if (!ValidationUtil.isValidName(name)) {
            return null;
        }

        if (!ValidationUtil.isValidAge(age)) {
            return null;
        }

        if (!isValidMasterValue(
                gender,
                MasterData.GENDERS)) {

            return null;
        }

        if (!ValidationUtil.isValidEmail(email)) {
            return null;
        }

        if (emailExists(email)) {
            return null;
        }

        if (!ValidationUtil.isValidMobile(mobile)) {
            return null;
        }

        if (mobileExists(mobile)) {
            return null;
        }

        if (!isValidMasterValue(
                department,
                MasterData.DEPARTMENTS)) {

            return null;
        }

        if (!isValidMasterValue(
                employeeType,
                MasterData.EMPLOYEE_TYPES)) {

            return null;
        }

        if (!ValidationUtil.isValidSalary(salary)) {
            return null;
        }

        if (!ValidationUtil.isValidJoiningDate(joiningDate)) {
            return null;
        }

        if (!isValidMasterValue(
                status,
                MasterData.STATUSES)) {

            return null;
        }

        String employeeId =
                generateEmployeeId();

        Employee employee;

        switch (employeeType) {

            case "Developer":

                employee = new Developer(
                        employeeId,
                        name,
                        age,
                        gender,
                        email,
                        mobile,
                        department,
                        salary,
                        joiningDate,
                        status
                );

                break;

            case "Tester":

                employee = new Tester(
                        employeeId,
                        name,
                        age,
                        gender,
                        email,
                        mobile,
                        department,
                        salary,
                        joiningDate,
                        status
                );

                break;

            case "HR Executive":

                employee = new HRExecutive(
                        employeeId,
                        name,
                        age,
                        gender,
                        email,
                        mobile,
                        department,
                        salary,
                        joiningDate,
                        status
                );

                break;

            case "Manager":

                employee = new Manager(
                        employeeId,
                        name,
                        age,
                        gender,
                        email,
                        mobile,
                        department,
                        salary,
                        joiningDate,
                        status
                );

                break;

            default:
                return null;
        }

        employees[employeeCount] = employee;

        employeeCount++;
        nextEmployeeNumber++;

        return employee;
    }

    // =========================================================
    // FIND BY ID
    // =========================================================

    @Override
    public Employee findById(String employeeId) {

        if (!ValidationUtil.isValidEmployeeId(employeeId)) {
            return null;
        }

        for (int i = 0; i < employeeCount; i++) {

            if (employees[i]
                    .getEmployeeId()
                    .equalsIgnoreCase(employeeId)) {

                return employees[i];
            }
        }

        return null;
    }

    // =========================================================
    // FIND BY EMAIL
    // =========================================================

    @Override
    public Employee findByEmail(String email) {

        if (!ValidationUtil.isValidEmail(email)) {
            return null;
        }

        for (int i = 0; i < employeeCount; i++) {

            if (employees[i]
                    .getEmail()
                    .equalsIgnoreCase(email)) {

                return employees[i];
            }
        }

        return null;
    }

    // =========================================================
    // FIND BY MOBILE
    // =========================================================

    @Override
    public Employee findByMobile(String mobile) {

        if (!ValidationUtil.isValidMobile(mobile)) {
            return null;
        }

        for (int i = 0; i < employeeCount; i++) {

            if (employees[i]
                    .getMobileNumber()
                    .equals(mobile)) {

                return employees[i];
            }
        }

        return null;
    }

    // =========================================================
    // SEARCH BY NAME
    // =========================================================

    @Override
    public boolean searchByName(String name) {

        if (!ValidationUtil.isValidName(name)) {
            return false;
        }

        boolean found = false;

        for (int i = 0; i < employeeCount; i++) {

            if (employees[i]
                    .getEmployeeName()
                    .equalsIgnoreCase(name)) {

                employees[i].displayDetails();

                found = true;
            }
        }

        return found;
    }

    // =========================================================
    // DUPLICATE EMAIL
    // =========================================================

    @Override
    public boolean emailExists(String email) {

        if (!ValidationUtil.isValidEmail(email)) {
            return false;
        }

        for (int i = 0; i < employeeCount; i++) {

            if (employees[i]
                    .getEmail()
                    .equalsIgnoreCase(email)) {

                return true;
            }
        }

        return false;
    }

    // =========================================================
    // DUPLICATE MOBILE
    // =========================================================

    @Override
    public boolean mobileExists(String mobile) {

        if (!ValidationUtil.isValidMobile(mobile)) {
            return false;
        }

        for (int i = 0; i < employeeCount; i++) {

            if (employees[i]
                    .getMobileNumber()
                    .equals(mobile)) {

                return true;
            }
        }

        return false;
    }

    // =========================================================
    // UPDATE EMAIL
    // =========================================================

    @Override
    public boolean updateEmail(
            Employee employee,
            String newEmail) {

        if (employee == null) {
            return false;
        }

        if (!ValidationUtil.isValidEmail(newEmail)) {
            return false;
        }

        Employee existingEmployee =
                findByEmail(newEmail);

        if (existingEmployee != null
                && existingEmployee != employee) {

            return false;
        }

        employee.setEmail(newEmail);

        return true;
    }

    // =========================================================
    // UPDATE MOBILE
    // =========================================================

    @Override
    public boolean updateMobile(
            Employee employee,
            String newMobile) {

        if (employee == null) {
            return false;
        }

        if (!ValidationUtil.isValidMobile(newMobile)) {
            return false;
        }

        Employee existingEmployee =
                findByMobile(newMobile);

        if (existingEmployee != null
                && existingEmployee != employee) {

            return false;
        }

        employee.setMobileNumber(newMobile);

        return true;
    }

    // =========================================================
    // UPDATE DEPARTMENT
    // =========================================================

    @Override
    public boolean updateDepartment(
            Employee employee,
            String newDepartment) {

        if (employee == null) {
            return false;
        }

        if (!isValidMasterValue(
                newDepartment,
                MasterData.DEPARTMENTS)) {

            return false;
        }

        employee.setDepartment(newDepartment);

        return true;
    }

    // =========================================================
    // UPDATE SALARY
    // =========================================================

    @Override
    public boolean updateSalary(
            Employee employee,
            double newSalary) {

        if (employee == null) {
            return false;
        }

        if (!ValidationUtil.isValidSalary(newSalary)) {
            return false;
        }

        employee.setSalary(newSalary);

        return true;
    }

    // =========================================================
    // UPDATE STATUS
    // =========================================================

    @Override
    public boolean updateStatus(
            Employee employee,
            String newStatus) {

        if (employee == null) {
            return false;
        }

        if (!isValidMasterValue(
                newStatus,
                MasterData.STATUSES)) {

            return false;
        }

        employee.setEmploymentStatus(newStatus);

        return true;
    }

    // =========================================================
    // REMOVE EMPLOYEE
    // =========================================================

    @Override
    public boolean removeEmployee(String employeeId) {

        if (!ValidationUtil.isValidEmployeeId(employeeId)) {
            return false;
        }

        for (int i = 0; i < employeeCount; i++) {

            if (employees[i]
                    .getEmployeeId()
                    .equalsIgnoreCase(employeeId)) {

                for (int j = i;
                     j < employeeCount - 1;
                     j++) {

                    employees[j] =
                            employees[j + 1];
                }

                employees[employeeCount - 1] = null;

                employeeCount--;

                return true;
            }
        }

        return false;
    }

    // =========================================================
    // MASTER DATA VALIDATION
    // =========================================================

    private boolean isValidMasterValue(
            String value,
            String[] allowedValues) {

        if (ValidationUtil.isBlank(value)) {
            return false;
        }

        for (int i = 0;
             i < allowedValues.length;
             i++) {

            if (allowedValues[i]
                    .equalsIgnoreCase(value)) {

                return true;
            }
        }

        return false;
    }
}