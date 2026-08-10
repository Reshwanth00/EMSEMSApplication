package com.tekpyramid.ui;

import com.tekpyramid.multithreading.MultithreadingDemoService;
import com.tekpyramid.util.InputUtil;

import java.util.Scanner;

public class DashboardMenu {

    private final Scanner scanner;
    private final EmployeeMenu employeeMenu;
    private final ReportMenu reportMenu;
    private final MultithreadingMenu multithreadingMenu;

    public DashboardMenu(
            Scanner scanner,
            EmployeeMenu employeeMenu,
            ReportMenu reportMenu,
            MultithreadingMenu multithreadingMenu) {

        this.scanner = scanner;
        this.employeeMenu = employeeMenu;
        this.reportMenu = reportMenu;
        this.multithreadingMenu = multithreadingMenu;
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
                    "3. Multithreading Demo"
            );

            System.out.println(
                    "4. Logout"
            );

            System.out.println(
                    "5. Exit Application"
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

                    multithreadingMenu.show();
                    break;

                case "4":

                    return 4;

                case "5":

                    return 5;

                default:

                    System.out.println(
                            "Invalid menu selection. Please try again."
                    );
            }
        }
    }

    public static class MultithreadingMenu {

        private final InputUtil inputUtil;
        private final MultithreadingDemoService demoService;

        public MultithreadingMenu(
                Scanner scanner,
                MultithreadingDemoService demoService) {

            this.inputUtil =
                    new InputUtil(scanner);

            this.demoService =
                    demoService;
        }

        public void show() {

            boolean running = true;

            while (running) {

                printMenu();

                int choice =
                        inputUtil.readMenuChoice(
                                "Enter your choice: ",
                                0,
                                12
                        );

                try {

                    switch (choice) {

                        case 1:

                            demoService.runThreadAndRunnableDemo();
                            break;

                        case 2:

                            demoService.runLifecycleDemo();
                            break;

                        case 3:

                            demoService.runRaceConditionDemo();
                            break;

                        case 4:

                            demoService.runSynchronizedMethodDemo();
                            break;

                        case 5:

                            demoService.runObjectAndClassLockDemo();
                            break;

                        case 6:

                            demoService.runDeadlockAndPreventionDemo();
                            break;

                        case 7:

                            demoService.runThreadGroupDemo();
                            break;

                        case 8:

                            demoService.runExecutorServiceDemo();
                            break;

                        case 9:

                            demoService.runCallableFutureDemo();
                            break;

                        case 10:

                            demoService.runInvokeAllAndAnyDemo();
                            break;

                        case 11:

                            demoService.runVolatileVisibilityDemo();
                            break;

                        case 12:

                            demoService.runEdgeCasesDemo();
                            break;

                        case 0:

                            running = false;
                            break;

                        default:

                            System.out.println(
                                    "Invalid menu selection."
                            );
                    }

                } catch (Exception e) {

                    System.out.println(
                            "Multithreading demo failed, but EMS is still running."
                    );

                    System.out.println(
                            "Error: "
                                    + e.getClass().getSimpleName()
                                    + " - "
                                    + e.getMessage()
                    );
                }
            }
        }

        private void printMenu() {

            System.out.println(
                    "\n========== MULTITHREADING DEMO =========="
            );

            System.out.println(
                    "1. Thread and Runnable"
            );

            System.out.println(
                    "2. Thread Lifecycle and Methods"
            );

            System.out.println(
                    "3. Race Condition"
            );

            System.out.println(
                    "4. Fix Race Condition - synchronized"
            );

            System.out.println(
                    "5. Object Lock and Class Lock"
            );

            System.out.println(
                    "6. Deadlock and Prevention"
            );

            System.out.println(
                    "7. ThreadGroup"
            );

            System.out.println(
                    "8. ExecutorService Thread Pool"
            );

            System.out.println(
                    "9. Callable and Future"
            );

            System.out.println(
                    "10. invokeAll and invokeAny"
            );

            System.out.println(
                    "11. volatile - Visibility"
            );

            System.out.println(
                    "12. Edge Cases"
            );

            System.out.println(
                    "0. Back"
            );

            System.out.println(
                    "========================================="
            );
        }
    }
}