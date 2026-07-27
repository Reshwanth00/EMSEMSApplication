package com.tekpyramid.model;

public class Developer extends Employee {

    public Developer(
            String employeeId,
            String employeeName,
            int age,
            String gender,
            String email,
            String mobileNumber,
            String department,
            double salary,
            String joiningDate,
            String employmentStatus) {

        super(
                employeeId,
                employeeName,
                age,
                gender,
                email,
                mobileNumber,
                department,
                "Developer",
                salary,
                joiningDate,
                employmentStatus
        );
    }

    @Override
    public void performDailyWork() {
        System.out.println("\nDeveloper Responsibilities");
        System.out.println("- Develop features");
        System.out.println("- Fix defects");
        System.out.println("- Review code");
    }
}