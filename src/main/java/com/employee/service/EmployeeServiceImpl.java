package com.employee.service;

import com.employee.dao.EmployeeDAO;
import com.employee.model.Employee;

import java.util.List;

public class EmployeeServiceImpl
        implements EmployeeService {

    private final EmployeeDAO employeeDAO;

    public EmployeeServiceImpl(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }

    @Override
    public int createEmployee(Employee employee) {
        return employeeDAO.create(employee);
    }

    @Override
    public Employee getEmployee(int employeeId) {

        return employeeDAO.findById(employeeId)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Employee not found: "
                                        + employeeId
                        )
                );
    }

    @Override
    public List<Employee> getEmployees(
            int page,
            int pageSize
    ) {

        if (page < 1) {
            throw new IllegalArgumentException(
                    "Page must be >= 1"
            );
        }

        if (pageSize <= 0) {
            throw new IllegalArgumentException(
                    "Page size must be > 0"
            );
        }

        return employeeDAO.findAll(
                page,
                pageSize
        );
    }

    @Override
    public int getTotalEmployees() {
        return employeeDAO.getTotalEmployees();
    }

    @Override
    public boolean updateEmployee(Employee employee) {
        return employeeDAO.update(employee);
    }

    @Override
    public boolean deleteEmployee(int employeeId) {
        return employeeDAO.delete(employeeId);
    }
}