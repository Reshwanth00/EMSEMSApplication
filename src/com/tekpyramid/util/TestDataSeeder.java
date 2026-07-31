package com.tekpyramid.util;

import com.tekpyramid.service.EmployeeService;

public final class TestDataSeeder {

    private TestDataSeeder() {
    }

    public static void seed(EmployeeService employeeService) {

        if (employeeService.getEmployeeCount() > 0) {
            return;
        }

        employeeService.registerEmployee(
                "Reshwanth",
                24,
                "Male",
                "reshwanth@gmail.com",
                "9701010072",
                "Software Development",
                "Developer",
                2000000,
                "09-01-2024",
                "Active"
        );

        employeeService.registerEmployee(
                "Rahul",
                25,
                "Male",
                "rahul@gmail.com",
                "9909909901",
                "Quality Assurance (QA)",
                "Tester",
                800000,
                "15-03-2023",
                "Active"
        );

        employeeService.registerEmployee(
                "Priya",
                27,
                "Female",
                "priya@gmail.com",
                "9876543210",
                "Human Resources (HR)",
                "HR Executive",
                650000,
                "20-06-2022",
                "Active"
        );

        employeeService.registerEmployee(
                "Arjun",
                32,
                "Male",
                "arjun@gmail.com",
                "9123456780",
                "Project Management",
                "Manager",
                2500000,
                "10-02-2020",
                "Active"
        );

        employeeService.registerEmployee(
                "Sneha",
                26,
                "Female",
                "sneha@gmail.com",
                "9012345678",
                "Software Development",
                "Developer",
                1200000,
                "01-08-2023",
                "Inactive"
        );

        employeeService.registerEmployee(
                "Kiran",
                28,
                "Male",
                "kiran@gmail.com",
                "9345678901",
                "Quality Assurance (QA)",
                "Tester",
                950000,
                "11-11-2021",
                "Suspended"
        );

        employeeService.registerEmployee(
                "Anjali",
                30,
                "Female",
                "anjali@gmail.com",
                "9567890123",
                "Human Resources (HR)",
                "HR Executive",
                900000,
                "19-04-2021",
                "Inactive"
        );

        employeeService.registerEmployee(
                "Vikram",
                35,
                "Male",
                "vikram@gmail.com",
                "9789012345",
                "Project Management",
                "Manager",
                3000000,
                "07-07-2019",
                "Active"
        );

        employeeService.registerEmployee(
                "Meghana",
                23,
                "Female",
                "meghana@gmail.com",
                "9890123456",
                "Software Development",
                "Developer",
                600000,
                "10-01-2025",
                "Active"
        );

        employeeService.registerEmployee(
                "Rohit",
                29,
                "Male",
                "rohit@gmail.com",
                "9678901234",
                "Quality Assurance (QA)",
                "Tester",
                1100000,
                "05-05-2022",
                "Inactive"
        );

        System.out.println(
                "\n[DEV] Test employees loaded: "
                        + employeeService.getEmployeeCount()
        );
    }
}