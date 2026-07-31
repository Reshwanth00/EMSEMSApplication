package com.tekpyramid.service.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import com.tekpyramid.model.Employee;
import com.tekpyramid.service.EmployeeService;
import com.tekpyramid.service.ReportService;

public class ReportServiceImpl
        implements ReportService {

    private final EmployeeService employeeService;

    public ReportServiceImpl(
            EmployeeService employeeService) {

        this.employeeService =
                employeeService;
    }

    // =========================================================
    // TOTAL EMPLOYEES
    // =========================================================

    @Override
    public int getTotalEmployeeCount() {

        return employeeService
                .getEmployeeCount();
    }

    // =========================================================
    // HAS EMPLOYEES
    // =========================================================

    @Override
    public boolean hasEmployees() {

        return getTotalEmployeeCount() > 0;
    }

    // =========================================================
    // STATUS REPORT
    // =========================================================

    @Override
    public Map<String, Long> getStatusCounts() {

        return createCountMap(
                employeeService
                        .getEmployeesByStatus()
        );
    }

    // =========================================================
    // DEPARTMENT REPORT
    // =========================================================

    @Override
    public Map<String, Long> getDepartmentCounts() {

        return createCountMap(
                employeeService
                        .getEmployeesByDepartment()
        );
    }

    // =========================================================
    // EMPLOYEE TYPE REPORT
    // =========================================================

    @Override
    public Map<String, Long> getEmployeeTypeCounts() {

        return createCountMap(
                employeeService
                        .getEmployeesByType()
        );
    }

    // =========================================================
    // HIGHEST SALARY
    // =========================================================

    @Override
    public Employee getHighestPaidEmployee() {

        return employeeService
                .getHighestPaidEmployee();
    }

    // =========================================================
    // LOWEST SALARY
    // =========================================================

    @Override
    public Employee getLowestPaidEmployee() {

        return employeeService
                .getLowestPaidEmployee();
    }

    // =========================================================
    // AVERAGE SALARY
    // =========================================================

    @Override
    public double getAverageSalary() {

        return employeeService
                .getAverageSalary();
    }

    // =========================================================
    // CREATE COUNT MAP
    // =========================================================

    private Map<String, Long> createCountMap(
            Map<String, Set<Employee>> index) {

        Map<String, Long> counts =
                new LinkedHashMap<>();

        for (Map.Entry<String, Set<Employee>> entry
                : index.entrySet()) {

            counts.put(
                    entry.getKey(),
                    (long) entry.getValue().size()
            );
        }

        return counts;
    }
}