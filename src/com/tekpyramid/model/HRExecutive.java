package com.tekpyramid.model;

public class HRExecutive extends Employee {

    public HRExecutive(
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
                "HR Executive",
                salary,
                joiningDate,
                employmentStatus
        );
    }

    @Override
    public void performDailyWork() {
        System.out.println("\nHR Executive Responsibilities");
        System.out.println("- Conduct interviews");
        System.out.println("- Manage employee records");
        System.out.println("- Coordinate onboarding");
    }
}