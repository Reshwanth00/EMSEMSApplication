package com.employee.service;

import com.employee.model.Employee;

import java.util.List;

public interface EmployeeService {

    // CREATE
    int createEmployee(Employee employee);

    // READ - single employee
    Employee getEmployee(int employeeId);

    // READ - all employees with pagination
    List<Employee> getEmployees(
            int page,
            int pageSize
    );

    // Total employee count
    int getTotalEmployees();

    // UPDATE
    boolean updateEmployee(Employee employee);

    // DELETE
    boolean deleteEmployee(int employeeId);
}