package com.tekpyramid.multithreading;

import java.util.Set;
import java.util.concurrent.Callable;

import com.tekpyramid.model.Employee;
import com.tekpyramid.service.EmployeeService;

public class ActiveEmployeesTask
        implements Callable<Integer> {

    private final EmployeeService employeeService;

    public ActiveEmployeesTask(
            EmployeeService employeeService) {

        this.employeeService =
                employeeService;
    }

    @Override
    public Integer call() {

        System.out.println(
                "ActiveEmployeesTask | thread="
                        + Thread.currentThread().getName()
        );

        Set<Employee> employees =
                employeeService
                        .getEmployeesByStatus()
                        .get("Active");

        return employees == null
                ? 0
                : employees.size();
    }
}