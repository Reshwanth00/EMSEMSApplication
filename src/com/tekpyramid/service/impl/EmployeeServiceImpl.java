package com.tekpyramid.service.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.TreeMap;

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

    // =========================================================
    // PRIMARY STORAGE
    // =========================================================

    /*
     * Employee ID -> Employee
     *
     * LinkedHashMap:
     * - Average O(1) lookup
     * - Preserves employee registration order
     */
    private final Map<String, Employee> employeesById;

    // =========================================================
    // UNIQUE INDEXES
    // =========================================================

    /*
     * Normalized Email -> Employee
     *
     * Used for:
     * - Unique email verification
     * - Search by email
     */
    private final Map<String, Employee> employeesByEmail;

    /*
     * Mobile -> Employee
     *
     * Used for:
     * - Unique mobile verification
     * - Search by mobile
     */
    private final Map<String, Employee> employeesByMobile;

    // =========================================================
    // REPORT INDEXES
    // =========================================================

    /*
     * Status -> Employees
     *
     * Example:
     *
     * Active    -> [EMP001, EMP003]
     * Inactive  -> [EMP002]
     * Suspended -> []
     */
    private final Map<String, Set<Employee>> employeesByStatus;

    /*
     * Department -> Employees
     */
    private final Map<String, Set<Employee>> employeesByDepartment;

    /*
     * Employee Type -> Employees
     */
    private final Map<String, Set<Employee>> employeesByType;

    // =========================================================
    // SALARY INDEX
    // =========================================================

    /*
     * Salary -> Employees
     *
     * TreeMap keeps salaries sorted.
     *
     * firstEntry() -> lowest salary
     * lastEntry()  -> highest salary
     *
     * Set is required because multiple employees
     * can have the same salary.
     */
    private final NavigableMap<Double, Set<Employee>> employeesBySalary;

    /*
     * Maintained during:
     *
     * register
     * salary update
     * employee removal
     *
     * This makes average salary O(1).
     */
    private double totalSalary;

    private int nextEmployeeNumber;

    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public EmployeeServiceImpl() {

        employeesById =
                new LinkedHashMap<>();

        employeesByEmail =
                new HashMap<>();

        employeesByMobile =
                new HashMap<>();

        employeesByStatus =
                new LinkedHashMap<>();

        employeesByDepartment =
                new LinkedHashMap<>();

        employeesByType =
                new LinkedHashMap<>();

        employeesBySalary =
                new TreeMap<>();

        initializeIndex(
                employeesByStatus,
                MasterData.STATUSES
        );

        initializeIndex(
                employeesByDepartment,
                MasterData.DEPARTMENTS
        );

        initializeIndex(
                employeesByType,
                MasterData.EMPLOYEE_TYPES
        );

        totalSalary = 0.0;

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

        // -----------------------------------------------------
        // BASIC VALIDATION
        // -----------------------------------------------------

        if (!ValidationUtil.isValidName(name)
                || !ValidationUtil.isValidAge(age)
                || !ValidationUtil.isValidEmail(email)
                || !ValidationUtil.isValidMobile(mobile)
                || !ValidationUtil.isValidSalary(salary)
                || !ValidationUtil.isValidJoiningDate(joiningDate)) {

            return null;
        }

        // -----------------------------------------------------
        // MASTER DATA VALIDATION
        // -----------------------------------------------------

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

        // -----------------------------------------------------
        // UNIQUE VALIDATION
        // -----------------------------------------------------

        if (emailExists(email)) {
            return null;
        }

        if (mobileExists(mobile)) {
            return null;
        }

        // -----------------------------------------------------
        // CREATE EMPLOYEE
        // -----------------------------------------------------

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

        // -----------------------------------------------------
        // PRIMARY INDEX
        // -----------------------------------------------------

        employeesById.put(
                employeeId,
                employee
        );

        // -----------------------------------------------------
        // UNIQUE INDEXES
        // -----------------------------------------------------

        employeesByEmail.put(
                normalizeEmail(email),
                employee
        );

        employeesByMobile.put(
                mobile,
                employee
        );

        // -----------------------------------------------------
        // REPORT INDEXES
        // -----------------------------------------------------

        addToIndex(
                employeesByStatus,
                status,
                employee
        );

        addToIndex(
                employeesByDepartment,
                department,
                employee
        );

        addToIndex(
                employeesByType,
                employeeType,
                employee
        );

        // -----------------------------------------------------
        // SALARY INDEX
        // -----------------------------------------------------

        addToSalaryIndex(employee);

        totalSalary += salary;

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

        return Collections.unmodifiableList(
                matches
        );
    }

    // =========================================================
    // GET ALL EMPLOYEES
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

        return employeesByMobile.containsKey(
                mobile
        );
    }

    // =========================================================
    // UPDATE EMAIL
    // =========================================================

    @Override
    public boolean updateEmail(
            Employee employee,
            String newEmail) {

        if (!isManagedEmployee(employee)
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

        if (oldEmail.equals(normalizedNewEmail)) {

            // Allows changing only casing while keeping
            // the same employee/index.
            employee.setEmail(newEmail);

            return true;
        }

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

        if (!isManagedEmployee(employee)
                || !ValidationUtil.isValidMobile(
                newMobile)) {

            return false;
        }

        Employee existingEmployee =
                employeesByMobile.get(
                        newMobile
                );

        if (existingEmployee != null
                && existingEmployee != employee) {

            return false;
        }

        String oldMobile =
                employee.getMobileNumber();

        if (oldMobile.equals(newMobile)) {
            return true;
        }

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

        if (!isManagedEmployee(employee)) {
            return false;
        }

        if (!isValidMasterValue(
                newDepartment,
                MasterData.DEPARTMENTS)) {

            return false;
        }

        String oldDepartment =
                employee.getDepartment();

        if (oldDepartment.equalsIgnoreCase(
                newDepartment)) {

            return true;
        }

        // Remove employee from old department bucket.
        removeFromIndex(
                employeesByDepartment,
                oldDepartment,
                employee
        );

        employee.setDepartment(
                newDepartment
        );

        // Add employee to new department bucket.
        addToIndex(
                employeesByDepartment,
                newDepartment,
                employee
        );

        return true;
    }

    // =========================================================
    // UPDATE SALARY
    // =========================================================

    @Override
    public boolean updateSalary(
            Employee employee,
            double newSalary) {

        if (!isManagedEmployee(employee)
                || !ValidationUtil.isValidSalary(
                newSalary)) {

            return false;
        }

        double oldSalary =
                employee.getSalary();

        if (Double.compare(
                oldSalary,
                newSalary) == 0) {

            return true;
        }

        // Remove from old salary bucket.
        removeFromSalaryIndex(
                employee,
                oldSalary
        );

        // Remove old salary from running total.
        totalSalary -= oldSalary;

        // Update employee.
        employee.setSalary(newSalary);

        // Add employee to new salary bucket.
        addToSalaryIndex(employee);

        // Add new salary to running total.
        totalSalary += newSalary;

        return true;
    }

    // =========================================================
    // UPDATE STATUS
    // =========================================================

    @Override
    public boolean updateStatus(
            Employee employee,
            String newStatus) {

        if (!isManagedEmployee(employee)) {
            return false;
        }

        if (!isValidMasterValue(
                newStatus,
                MasterData.STATUSES)) {

            return false;
        }

        String oldStatus =
                employee.getEmploymentStatus();

        if (oldStatus.equalsIgnoreCase(
                newStatus)) {

            return true;
        }

        removeFromIndex(
                employeesByStatus,
                oldStatus,
                employee
        );

        employee.setEmploymentStatus(
                newStatus
        );

        addToIndex(
                employeesByStatus,
                newStatus,
                employee
        );

        return true;
    }

    // =========================================================
    // REMOVE EMPLOYEE
    // =========================================================

    @Override
    public boolean removeEmployee(
            String employeeId) {

        if (!ValidationUtil.isValidEmployeeId(
                employeeId)) {

            return false;
        }

        String normalizedId =
                normalizeEmployeeId(
                        employeeId
                );

        Employee employee =
                employeesById.remove(
                        normalizedId
                );

        if (employee == null) {
            return false;
        }

        // -----------------------------------------------------
        // UNIQUE INDEXES
        // -----------------------------------------------------

        employeesByEmail.remove(
                normalizeEmail(
                        employee.getEmail()
                )
        );

        employeesByMobile.remove(
                employee.getMobileNumber()
        );

        // -----------------------------------------------------
        // REPORT INDEXES
        // -----------------------------------------------------

        removeFromIndex(
                employeesByStatus,
                employee.getEmploymentStatus(),
                employee
        );

        removeFromIndex(
                employeesByDepartment,
                employee.getDepartment(),
                employee
        );

        removeFromIndex(
                employeesByType,
                employee.getEmployeeType(),
                employee
        );

        // -----------------------------------------------------
        // SALARY INDEX
        // -----------------------------------------------------

        removeFromSalaryIndex(
                employee,
                employee.getSalary()
        );

        totalSalary -=
                employee.getSalary();

        return true;
    }

    // =========================================================
    // STATUS INDEX
    // =========================================================

    @Override
    public Map<String, Set<Employee>>
    getEmployeesByStatus() {

        return createReadOnlyIndex(
                employeesByStatus
        );
    }

    // =========================================================
    // DEPARTMENT INDEX
    // =========================================================

    @Override
    public Map<String, Set<Employee>>
    getEmployeesByDepartment() {

        return createReadOnlyIndex(
                employeesByDepartment
        );
    }

    // =========================================================
    // EMPLOYEE TYPE INDEX
    // =========================================================

    @Override
    public Map<String, Set<Employee>>
    getEmployeesByType() {

        return createReadOnlyIndex(
                employeesByType
        );
    }

    // =========================================================
    // HIGHEST PAID
    // =========================================================

    @Override
    public Employee getHighestPaidEmployee() {

        if (employeesBySalary.isEmpty()) {
            return null;
        }

        return employeesBySalary
                .lastEntry()
                .getValue()
                .iterator()
                .next();
    }

    // =========================================================
    // LOWEST PAID
    // =========================================================

    @Override
    public Employee getLowestPaidEmployee() {

        if (employeesBySalary.isEmpty()) {
            return null;
        }

        return employeesBySalary
                .firstEntry()
                .getValue()
                .iterator()
                .next();
    }

    // =========================================================
    // AVERAGE SALARY
    // =========================================================

    @Override
    public double getAverageSalary() {

        if (employeesById.isEmpty()) {
            return 0.0;
        }

        return totalSalary
                / employeesById.size();
    }

    // =========================================================
    // INITIALIZE INDEX
    // =========================================================

    private void initializeIndex(
            Map<String, Set<Employee>> index,
            List<String> values) {

        for (String value : values) {

            index.put(
                    value,
                    new LinkedHashSet<>()
            );
        }
    }

    // =========================================================
    // ADD TO INDEX
    // =========================================================

    private void addToIndex(
            Map<String, Set<Employee>> index,
            String key,
            Employee employee) {

        index.computeIfAbsent(
                key,
                ignored -> new LinkedHashSet<>()
        ).add(employee);
    }

    // =========================================================
    // REMOVE FROM INDEX
    // =========================================================

    private void removeFromIndex(
            Map<String, Set<Employee>> index,
            String key,
            Employee employee) {

        Set<Employee> employees =
                index.get(key);

        if (employees == null) {
            return;
        }

        employees.remove(employee);

        /*
         * We intentionally DO NOT remove an empty master-data
         * bucket because reports should still display:
         *
         * Active : 0
         * Inactive : 0
         * etc.
         */
    }

    // =========================================================
    // SALARY INDEX - ADD
    // =========================================================

    private void addToSalaryIndex(
            Employee employee) {

        employeesBySalary
                .computeIfAbsent(
                        employee.getSalary(),
                        ignored ->
                                new LinkedHashSet<>()
                )
                .add(employee);
    }

    // =========================================================
    // SALARY INDEX - REMOVE
    // =========================================================

    private void removeFromSalaryIndex(
            Employee employee,
            double salary) {

        Set<Employee> employees =
                employeesBySalary.get(
                        salary
                );

        if (employees == null) {
            return;
        }

        employees.remove(employee);

        if (employees.isEmpty()) {

            employeesBySalary.remove(
                    salary
            );
        }
    }

    // =========================================================
    // READ-ONLY REPORT INDEX
    // =========================================================

    private Map<String, Set<Employee>>
    createReadOnlyIndex(
            Map<String, Set<Employee>> source) {

        Map<String, Set<Employee>> result =
                new LinkedHashMap<>();

        for (Map.Entry<String, Set<Employee>> entry
                : source.entrySet()) {

            result.put(
                    entry.getKey(),
                    Collections.unmodifiableSet(
                            entry.getValue()
                    )
            );
        }

        return Collections.unmodifiableMap(
                result
        );
    }

    // =========================================================
    // MANAGED EMPLOYEE CHECK
    // =========================================================

    private boolean isManagedEmployee(
            Employee employee) {

        if (employee == null) {
            return false;
        }

        Employee storedEmployee =
                employeesById.get(
                        normalizeEmployeeId(
                                employee.getEmployeeId()
                        )
                );

        return storedEmployee == employee;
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

    private String normalizeEmail(
            String email) {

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