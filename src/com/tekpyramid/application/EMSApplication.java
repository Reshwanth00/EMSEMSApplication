package com.tekpyramid.application;

import java.util.Scanner;

import com.tekpyramid.multithreading.MultithreadingDemoService;
import com.tekpyramid.service.AuthenticationService;
import com.tekpyramid.service.EmployeeService;
import com.tekpyramid.service.ReportService;
import com.tekpyramid.service.impl.AuthenticationServiceImpl;
import com.tekpyramid.service.impl.EmployeeServiceImpl;
import com.tekpyramid.service.impl.ReportServiceImpl;
import com.tekpyramid.ui.DashboardMenu;
import com.tekpyramid.ui.EmployeeMenu;
import com.tekpyramid.ui.LoginMenu;
import com.tekpyramid.ui.ReportMenu;
import com.tekpyramid.util.TestDataSeeder;

public class EMSApplication {

    private static final boolean LOAD_TEST_DATA = true;

    public static void main(String[] args) {

        Scanner scanner =
                new Scanner(System.in);

        // ==========================================
        // SERVICE OBJECTS
        // ==========================================

        AuthenticationService authenticationService =
                new AuthenticationServiceImpl();

        EmployeeService employeeService =
                new EmployeeServiceImpl();

        if (LOAD_TEST_DATA) {
            TestDataSeeder.seed(employeeService);
        }

        ReportService reportService =
                new ReportServiceImpl(
                        employeeService
                );

        // ==========================================
        // MULTITHREADING DEMO SERVICE
        // ==========================================

        MultithreadingDemoService multithreadingDemoService =
                new MultithreadingDemoService(
                        employeeService
                );

        // ==========================================
        // UI OBJECTS
        // ==========================================

        LoginMenu loginMenu =
                new LoginMenu(
                        scanner,
                        authenticationService
                );

        EmployeeMenu employeeMenu =
                new EmployeeMenu(
                        scanner,
                        employeeService
                );

        ReportMenu reportMenu =
                new ReportMenu(
                        scanner,
                        reportService
                );

        DashboardMenu.MultithreadingMenu multithreadingMenu =
                new DashboardMenu.MultithreadingMenu(
                        scanner,
                        multithreadingDemoService
                );

        DashboardMenu dashboardMenu =
                new DashboardMenu(
                        scanner,
                        employeeMenu,
                        reportMenu,
                        multithreadingMenu
                );

        // ==========================================
        // APPLICATION START
        // ==========================================

        displayWelcomeScreen();

        boolean applicationRunning = true;

        while (applicationRunning) {

            boolean authenticated =
                    loginMenu.show();

            if (!authenticated) {

                System.out.println(
                        "Application is closing."
                );

                break;
            }

            boolean sessionActive = true;

            while (sessionActive) {

                int choice =
                        dashboardMenu.show();

                switch (choice) {

                    case 4:

                        System.out.println(
                                "\nYou have been logged out successfully."
                        );

                        sessionActive = false;

                        break;

                    case 5:

                        System.out.println(
                                "\nThank you for using EMS."
                        );

                        sessionActive = false;
                        applicationRunning = false;

                        break;

                    default:
                        break;
                }
            }
        }

        scanner.close();
    }

    private static void displayWelcomeScreen() {

        System.out.println(
                "=========================================="
        );

        System.out.println(
                "       TechNova Solutions Pvt. Ltd."
        );

        System.out.println(
                "       Employee Management System"
        );

        System.out.println(
                "              Version 2.0"
        );

        System.out.println(
                "=========================================="
        );

        System.out.println(
                "Welcome to Employee Management System!"
        );
    }
}