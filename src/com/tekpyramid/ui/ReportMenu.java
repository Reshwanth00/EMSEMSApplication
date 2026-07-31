package com.tekpyramid.ui;

import java.util.Map;
import java.util.Scanner;

import com.tekpyramid.model.Employee;
import com.tekpyramid.service.ReportService;
import com.tekpyramid.util.InputUtil;

public class ReportMenu {

    private final ReportService reportService;
    private final InputUtil inputUtil;

    public ReportMenu(
            Scanner scanner,
            ReportService reportService) {

        this.reportService =
                reportService;

        this.inputUtil =
                new InputUtil(scanner);
    }

    public void show() {

        boolean running = true;

        while (running) {

            System.out.println(
                    "\n========== REPORTS =========="
            );

            System.out.println(
                    "1. Employee Status Summary"
            );

            System.out.println(
                    "2. Department-wise Report"
            );

            System.out.println(
                    "3. Employee Type-wise Report"
            );

            System.out.println(
                    "4. Salary Report"
            );

            System.out.println(
                    "5. Complete Employee Report"
            );

            System.out.println(
                    "6. Back to Dashboard"
            );

            System.out.println(
                    "============================="
            );

            int choice =
                    inputUtil.readMenuChoice(
                            "Enter your choice: ",
                            1,
                            6
                    );

            if (choice == 6) {

                running = false;
                continue;
            }

            if (!reportService.hasEmployees()) {

                System.out.println(
                        "\nNo employee data available."
                );

                continue;
            }

            switch (choice) {

                case 1:
                    displayStatusReport();
                    break;

                case 2:
                    displayDepartmentReport();
                    break;

                case 3:
                    displayEmployeeTypeReport();
                    break;

                case 4:
                    displaySalaryReport();
                    break;

                case 5:
                    displayCompleteReport();
                    break;
            }
        }
    }

    // =========================================================
    // STATUS
    // =========================================================

    private void displayStatusReport() {

        Map<String, Long> counts =
                reportService.getStatusCounts();

        System.out.println(
                "\n========== EMPLOYEE STATUS REPORT =========="
        );

        System.out.println(
                "Total Employees     : "
                        + reportService.getTotalEmployeeCount()
        );

        System.out.println(
                "Active Employees    : "
                        + counts.get("Active")
        );

        System.out.println(
                "Inactive Employees  : "
                        + counts.get("Inactive")
        );

        System.out.println(
                "Suspended Employees : "
                        + counts.get("Suspended")
        );

        System.out.println(
                "============================================"
        );
    }

    // =========================================================
    // DEPARTMENT
    // =========================================================

    private void displayDepartmentReport() {

        Map<String, Long> counts =
                reportService.getDepartmentCounts();

        System.out.println(
                "\n========== DEPARTMENT REPORT =========="
        );

        for (Map.Entry<String, Long> entry
                : counts.entrySet()) {

            System.out.println(
                    entry.getKey()
                            + " : "
                            + entry.getValue()
            );
        }

        System.out.println(
                "\nTotal Employees : "
                        + reportService.getTotalEmployeeCount()
        );

        System.out.println(
                "======================================="
        );
    }

    // =========================================================
    // EMPLOYEE TYPE
    // =========================================================

    private void displayEmployeeTypeReport() {

        Map<String, Long> counts =
                reportService.getEmployeeTypeCounts();

        System.out.println(
                "\n========== EMPLOYEE TYPE REPORT =========="
        );

        for (Map.Entry<String, Long> entry
                : counts.entrySet()) {

            System.out.println(
                    entry.getKey()
                            + " : "
                            + entry.getValue()
            );
        }

        System.out.println(
                "\nTotal Employees : "
                        + reportService.getTotalEmployeeCount()
        );

        System.out.println(
                "=========================================="
        );
    }

    // =========================================================
    // SALARY
    // =========================================================

    private void displaySalaryReport() {

        Employee highest =
                reportService
                        .getHighestPaidEmployee();

        Employee lowest =
                reportService
                        .getLowestPaidEmployee();

        System.out.println(
                "\n========== SALARY REPORT =========="
        );

        System.out.println(
                "\nHighest Salary"
        );

        System.out.println(
                "Employee ID : "
                        + highest.getEmployeeId()
        );

        System.out.println(
                "Name        : "
                        + highest.getEmployeeName()
        );

        System.out.printf(
                "Salary      : %.2f%n",
                highest.getSalary()
        );

        System.out.println(
                "\nLowest Salary"
        );

        System.out.println(
                "Employee ID : "
                        + lowest.getEmployeeId()
        );

        System.out.println(
                "Name        : "
                        + lowest.getEmployeeName()
        );

        System.out.printf(
                "Salary      : %.2f%n",
                lowest.getSalary()
        );

        System.out.printf(
                "%nAverage Salary : %.2f%n",
                reportService.getAverageSalary()
        );

        System.out.println(
                "==================================="
        );
    }

    // =========================================================
    // COMPLETE REPORT
    // =========================================================

    private void displayCompleteReport() {

        Map<String, Long> statusCounts =
                reportService.getStatusCounts();

        Map<String, Long> departmentCounts =
                reportService.getDepartmentCounts();

        Map<String, Long> typeCounts =
                reportService.getEmployeeTypeCounts();

        Employee highest =
                reportService
                        .getHighestPaidEmployee();

        Employee lowest =
                reportService
                        .getLowestPaidEmployee();

        System.out.println(
                "\n========== EMPLOYEE MANAGEMENT REPORT =========="
        );

        System.out.println(
                "\nTotal Employees : "
                        + reportService.getTotalEmployeeCount()
        );

        System.out.println(
                "\n----- STATUS -----"
        );

        for (Map.Entry<String, Long> entry
                : statusCounts.entrySet()) {

            System.out.println(
                    entry.getKey()
                            + " : "
                            + entry.getValue()
            );
        }

        System.out.println(
                "\n----- DEPARTMENTS -----"
        );

        for (Map.Entry<String, Long> entry
                : departmentCounts.entrySet()) {

            System.out.println(
                    entry.getKey()
                            + " : "
                            + entry.getValue()
            );
        }

        System.out.println(
                "\n----- EMPLOYEE TYPES -----"
        );

        for (Map.Entry<String, Long> entry
                : typeCounts.entrySet()) {

            System.out.println(
                    entry.getKey()
                            + " : "
                            + entry.getValue()
            );
        }

        System.out.println(
                "\n----- SALARY -----"
        );

        System.out.printf(
                "Highest Salary : %.2f (%s - %s)%n",
                highest.getSalary(),
                highest.getEmployeeId(),
                highest.getEmployeeName()
        );

        System.out.printf(
                "Lowest Salary  : %.2f (%s - %s)%n",
                lowest.getSalary(),
                lowest.getEmployeeId(),
                lowest.getEmployeeName()
        );

        System.out.printf(
                "Average Salary : %.2f%n",
                reportService.getAverageSalary()
        );

        System.out.println(
                "================================================"
        );
    }
}