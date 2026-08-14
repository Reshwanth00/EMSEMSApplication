package com.employee;

import com.employee.config.DatabaseConfig;
import com.employee.dao.EmployeeDAO;
import com.employee.dao.EmployeeDAOImpl;
import com.employee.service.EmployeeService;
import com.employee.service.EmployeeServiceImpl;
import com.employee.ui.EmployeeConsoleUI;

public class Main {

    public static void main(String[] args) {

        // DAO
        EmployeeDAO employeeDAO =
                new EmployeeDAOImpl();

        // Service
        EmployeeService employeeService =
                new EmployeeServiceImpl(employeeDAO);

        // Console UI
        EmployeeConsoleUI consoleUI =
                new EmployeeConsoleUI(employeeService);

        try {

            // Start application
            consoleUI.start();

        } finally {

            // Close HikariCP connection pool
            DatabaseConfig.close();
        }
    }
}