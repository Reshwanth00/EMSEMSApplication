package com.employee.dao;

import com.employee.model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeDAO {

    int create(Employee employee);

    Optional<Employee> findById(int employeeId);

    List<Employee> findAll(int page, int pageSize);

    int getTotalEmployees();

    boolean update(Employee employee);

    boolean delete(int employeeId);
}