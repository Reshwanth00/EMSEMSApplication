package com.tekpyramid.service.impl;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.tekpyramid.model.Employee;
import com.tekpyramid.service.EmployeeService;
import com.tekpyramid.service.ReportService;
import com.tekpyramid.util.MasterData;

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

        return employeeService.getEmployeeCount();
    }

    @Override
    public boolean hasEmployees() {

        return getTotalEmployeeCount() > 0;
    }

    // =========================================================
    // STATUS REPORT
    // =========================================================

    @Override
    public Map<String, Long> getStatusCounts() {

        Map<String, Long> counts =
                createEmptyCountMap(
                        MasterData.STATUSES
                );

        for (Employee employee
                : employeeService.getAllEmployees()) {

            String status =
                    employee.getEmploymentStatus();

            counts.put(
                    status,
                    counts.get(status) + 1
            );
        }

        return counts;
    }

    // =========================================================
    // DEPARTMENT REPORT
    // =========================================================

    @Override
    public Map<String, Long> getDepartmentCounts() {

        Map<String, Long> counts =
                createEmptyCountMap(
                        MasterData.DEPARTMENTS
                );

        for (Employee employee
                : employeeService.getAllEmployees()) {

            String department =
                    employee.getDepartment();

            counts.put(
                    department,
                    counts.get(department) + 1
            );
        }

        return counts;
    }

    // =========================================================
    // EMPLOYEE TYPE REPORT
    // =========================================================

    @Override
    public Map<String, Long> getEmployeeTypeCounts() {

        Map<String, Long> counts =
                createEmptyCountMap(
                        MasterData.EMPLOYEE_TYPES
                );

        for (Employee employee
                : employeeService.getAllEmployees()) {

            String employeeType =
                    employee.getEmployeeType();

            counts.put(
                    employeeType,
                    counts.get(employeeType) + 1
            );
        }

        return counts;
    }

    // =========================================================
    // HIGHEST SALARY
    // =========================================================

    @Override
    public Employee getHighestPaidEmployee() {

        Employee highestPaidEmployee = null;

        for (Employee employee
                : employeeService.getAllEmployees()) {

            if (highestPaidEmployee == null
                    || employee.getSalary()
                    > highestPaidEmployee.getSalary()) {

                highestPaidEmployee = employee;
            }
        }

        return highestPaidEmployee;
    }

    // =========================================================
    // LOWEST SALARY
    // =========================================================

    @Override
    public Employee getLowestPaidEmployee() {

        Employee lowestPaidEmployee = null;

        for (Employee employee
                : employeeService.getAllEmployees()) {

            if (lowestPaidEmployee == null
                    || employee.getSalary()
                    < lowestPaidEmployee.getSalary()) {

                lowestPaidEmployee = employee;
            }
        }

        return lowestPaidEmployee;
    }

    // =========================================================
    // AVERAGE SALARY
    // =========================================================

    @Override
    public double getAverageSalary() {

        if (!hasEmployees()) {
            return 0.0;
        }

        double totalSalary = 0.0;

        for (Employee employee
                : employeeService.getAllEmployees()) {

            totalSalary += employee.getSalary();
        }

        return totalSalary
                / getTotalEmployeeCount();
    }

    // =========================================================
    // CREATE ZERO COUNT MAP
    // =========================================================

    private Map<String, Long> createEmptyCountMap(
            List<String> values) {

        Map<String, Long> counts =
                new LinkedHashMap<>();

        for (String value : values) {

            counts.put(value, 0L);
        }

        return counts;
    }
}