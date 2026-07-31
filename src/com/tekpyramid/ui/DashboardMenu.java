package com.tekpyramid.ui;

import java.util.Scanner;

public class DashboardMenu {

    private final Scanner scanner;
    private final EmployeeMenu employeeMenu;
    private final ReportMenu reportMenu;

    public DashboardMenu(
            Scanner scanner,
            EmployeeMenu employeeMenu,
            ReportMenu reportMenu) {

        this.scanner = scanner;
        this.employeeMenu = employeeMenu;
        this.reportMenu = reportMenu;
    }

    public int show() {

        while (true) {

            System.out.println(
                    "\n========== DASHBOARD =========="
            );

            System.out.println(
                    "1. Employee Management"
            );

            System.out.println(
                    "2. Reports"
            );

            System.out.println(
                    "3. Logout"
            );

            System.out.println(
                    "4. Exit Application"
            );

            System.out.println(
                    "================================"
            );

            System.out.print(
                    "Enter your choice: "
            );

            String input =
                    scanner.nextLine().trim();

            switch (input) {

                case "1":

                    employeeMenu.show();
                    break;

                case "2":

                    reportMenu.show();
                    break;

                case "3":

                    return 3;

                case "4":

                    return 4;

                default:

                    System.out.println(
                            "Invalid menu selection. Please try again."
                    );
            }
        }
    }
}