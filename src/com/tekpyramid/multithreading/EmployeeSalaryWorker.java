package com.tekpyramid.multithreading;

import com.tekpyramid.model.Employee;

public class EmployeeSalaryWorker {

    private final Employee employee;

    public EmployeeSalaryWorker(Employee employee) {
        this.employee = employee;
    }

    public Employee getEmployee() {
        return employee;
    }

    // synchronized method

    public synchronized void incrementSalary() {

        employee.setSalary(
                employee.getSalary() + 1
        );
    }

    // synchronized block

    public void incrementSalaryWithBlock() {

        synchronized (this) {

            employee.setSalary(
                    employee.getSalary() + 1
            );
        }
    }
}