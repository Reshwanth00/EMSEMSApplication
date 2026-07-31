package com.tekpyramid.service;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.tekpyramid.model.Employee;

public interface EmployeeService {

    int getEmployeeCount();

    Employee registerEmployee(
            String name,
            int age,
            String gender,
            String email,
            String mobile,
            String department,
            String employeeType,
            double salary,
            String joiningDate,
            String status
    );

    Employee findById(String employeeId);

    Employee findByEmail(String email);

    Employee findByMobile(String mobile);

    List<Employee> findByName(String name);

    Collection<Employee> getAllEmployees();

    boolean emailExists(String email);

    boolean mobileExists(String mobile);

    boolean updateEmail(
            Employee employee,
            String newEmail
    );

    boolean updateMobile(
            Employee employee,
            String newMobile
    );

    boolean updateDepartment(
            Employee employee,
            String newDepartment
    );

    boolean updateSalary(
            Employee employee,
            double newSalary
    );

    boolean updateStatus(
            Employee employee,
            String newStatus
    );

    boolean removeEmployee(String employeeId);

    // =========================================================
    // REPORT INDEXES
    // =========================================================

    Map<String, Set<Employee>> getEmployeesByStatus();

    Map<String, Set<Employee>> getEmployeesByDepartment();

    Map<String, Set<Employee>> getEmployeesByType();

    // =========================================================
    // SALARY REPORT
    // =========================================================

    Employee getHighestPaidEmployee();

    Employee getLowestPaidEmployee();

    double getAverageSalary();
}