package com.tekpyramid.multithreading;

import java.util.concurrent.Callable;

import com.tekpyramid.service.EmployeeService;

public class TotalEmployeesTask
        implements Callable<Integer> {

    private final EmployeeService employeeService;

    public TotalEmployeesTask(
            EmployeeService employeeService) {

        this.employeeService =
                employeeService;
    }

    @Override
    public Integer call() {

        System.out.println(
                "TotalEmployeesTask | thread="
                        + Thread.currentThread().getName()
        );

        return employeeService.getEmployeeCount();
    }
}