package com.tekpyramid.service.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import com.tekpyramid.model.Developer;
import com.tekpyramid.model.Employee;
import com.tekpyramid.model.HRExecutive;
import com.tekpyramid.model.Manager;
import com.tekpyramid.model.Tester;
import com.tekpyramid.service.EmployeeService;
import com.tekpyramid.util.MasterData;
import com.tekpyramid.util.ValidationUtil;

public class EmployeeServiceImpl
        implements EmployeeService {

    /*
     * Primary storage.
     *
     * LinkedHashMap preserves registration order while
     * providing average O(1) lookup by Employee ID.
     */
    private final Map<String, Employee> employeesById;

    /*
     * Secondary indexes for unique email/mobile lookup.
     */
    private final Map<String, Employee> employeesByEmail;
    private final Map<String, Employee> employeesByMobile;

    private int nextEmployeeNumber;

    public EmployeeServiceImpl() {

        employeesById = new LinkedHashMap<>();
        employeesByEmail = new HashMap<>();
        employeesByMobile = new HashMap<>();

        nextEmployeeNumber = 1;
    }

    // =========================================================
    // EMPLOYEE COUNT
    // =========================================================

    @Override
    public int getEmployeeCount() {

        return employeesById.size();
    }

    // =========================================================
    // EMPLOYEE ID GENERATION
    // =========================================================

    private String generateEmployeeId() {

        String employeeId =
                String.format(
                        "EMP%03d",
                        nextEmployeeNumber
                );

        nextEmployeeNumber++;

        return employeeId;
    }

    // =========================================================
    // REGISTER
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

        if (!ValidationUtil.isValidName(name)
                || !ValidationUtil.isValidAge(age)
                || !ValidationUtil.isValidEmail(email)
                || !ValidationUtil.isValidMobile(mobile)
                || !ValidationUtil.isValidSalary(salary)
                || !ValidationUtil.isValidJoiningDate(joiningDate)) {

            return null;
        }

        if (!isValidMasterValue(
                gender,
                MasterData.GENDERS)) {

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

        if (!isValidMasterValue(
                status,
                MasterData.STATUSES)) {

            return null;
        }

        if (emailExists(email)) {
            return null;
        }

        if (mobileExists(mobile)) {
            return null;
        }

        String employeeId =
                generateEmployeeId();

        Employee employee =
                createEmployee(
                        employeeId,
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

        if (employee == null) {
            return null;
        }

        employeesById.put(
                employeeId,
                employee
        );

        employeesByEmail.put(
                normalizeEmail(email),
                employee
        );

        employeesByMobile.put(
                mobile,
                employee
        );

        return employee;
    }

    // =========================================================
    // EMPLOYEE FACTORY
    // =========================================================

    private Employee createEmployee(
            String employeeId,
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

        switch (employeeType) {

            case "Developer":

                return new Developer(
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

            case "Tester":

                return new Tester(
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

            case "HR Executive":

                return new HRExecutive(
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

            case "Manager":

                return new Manager(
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

            default:

                return null;
        }
    }

    // =========================================================
    // FIND BY ID
    // =========================================================

    @Override
    public Employee findById(String employeeId) {

        if (!ValidationUtil.isValidEmployeeId(
                employeeId)) {

            return null;
        }

        return employeesById.get(
                normalizeEmployeeId(employeeId)
        );
    }

    // =========================================================
    // FIND BY EMAIL
    // =========================================================

    @Override
    public Employee findByEmail(String email) {

        if (!ValidationUtil.isValidEmail(email)) {
            return null;
        }

        return employeesByEmail.get(
                normalizeEmail(email)
        );
    }

    // =========================================================
    // FIND BY MOBILE
    // =========================================================

    @Override
    public Employee findByMobile(String mobile) {

        if (!ValidationUtil.isValidMobile(mobile)) {
            return null;
        }

        return employeesByMobile.get(mobile);
    }

    // =========================================================
    // FIND BY NAME
    // =========================================================

    @Override
    public List<Employee> findByName(String name) {

        if (!ValidationUtil.isValidName(name)) {

            return Collections.emptyList();
        }

        List<Employee> matches =
                new ArrayList<>();

        for (Employee employee
                : employeesById.values()) {

            if (employee
                    .getEmployeeName()
                    .equalsIgnoreCase(name)) {

                matches.add(employee);
            }
        }

        return matches;
    }

    // =========================================================
    // GET ALL
    // =========================================================

    @Override
    public Collection<Employee> getAllEmployees() {

        return Collections.unmodifiableCollection(
                employeesById.values()
        );
    }

    // =========================================================
    // UNIQUE EMAIL
    // =========================================================

    @Override
    public boolean emailExists(String email) {

        if (!ValidationUtil.isValidEmail(email)) {
            return false;
        }

        return employeesByEmail.containsKey(
                normalizeEmail(email)
        );
    }

    // =========================================================
    // UNIQUE MOBILE
    // =========================================================

    @Override
    public boolean mobileExists(String mobile) {

        if (!ValidationUtil.isValidMobile(mobile)) {
            return false;
        }

        return employeesByMobile.containsKey(mobile);
    }

    // =========================================================
    // UPDATE EMAIL
    // =========================================================

    @Override
    public boolean updateEmail(
            Employee employee,
            String newEmail) {

        if (employee == null
                || !ValidationUtil.isValidEmail(
                newEmail)) {

            return false;
        }

        String normalizedNewEmail =
                normalizeEmail(newEmail);

        Employee existingEmployee =
                employeesByEmail.get(
                        normalizedNewEmail
                );

        if (existingEmployee != null
                && existingEmployee != employee) {

            return false;
        }

        String oldEmail =
                normalizeEmail(
                        employee.getEmail()
                );

        employeesByEmail.remove(oldEmail);

        employee.setEmail(newEmail);

        employeesByEmail.put(
                normalizedNewEmail,
                employee
        );

        return true;
    }

    // =========================================================
    // UPDATE MOBILE
    // =========================================================

    @Override
    public boolean updateMobile(
            Employee employee,
            String newMobile) {

        if (employee == null
                || !ValidationUtil.isValidMobile(
                newMobile)) {

            return false;
        }

        Employee existingEmployee =
                employeesByMobile.get(newMobile);

        if (existingEmployee != null
                && existingEmployee != employee) {

            return false;
        }

        String oldMobile =
                employee.getMobileNumber();

        employeesByMobile.remove(oldMobile);

        employee.setMobileNumber(newMobile);

        employeesByMobile.put(
                newMobile,
                employee
        );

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

        if (employee == null
                || !ValidationUtil.isValidSalary(
                newSalary)) {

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
    // REMOVE
    // =========================================================

    @Override
    public boolean removeEmployee(
            String employeeId) {

        if (!ValidationUtil.isValidEmployeeId(
                employeeId)) {

            return false;
        }

        Employee employee =
                employeesById.remove(
                        normalizeEmployeeId(employeeId)
                );

        if (employee == null) {
            return false;
        }

        employeesByEmail.remove(
                normalizeEmail(
                        employee.getEmail()
                )
        );

        employeesByMobile.remove(
                employee.getMobileNumber()
        );

        return true;
    }

    // =========================================================
    // MASTER DATA VALIDATION
    // =========================================================

    private boolean isValidMasterValue(
            String value,
            List<String> allowedValues) {

        if (ValidationUtil.isBlank(value)) {
            return false;
        }

        for (String allowedValue
                : allowedValues) {

            if (allowedValue.equalsIgnoreCase(
                    value)) {

                return true;
            }
        }

        return false;
    }

    // =========================================================
    // NORMALIZATION
    // =========================================================

    private String normalizeEmail(String email) {

        return email
                .trim()
                .toLowerCase(Locale.ROOT);
    }

    private String normalizeEmployeeId(
            String employeeId) {

        return employeeId
                .trim()
                .toUpperCase(Locale.ROOT);
    }
}