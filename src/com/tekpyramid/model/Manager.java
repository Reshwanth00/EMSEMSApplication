package com.tekpyramid.model;


public class Manager extends Employee {

    public Manager(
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
                "Manager",
                salary,
                joiningDate,
                employmentStatus
        );
    }

    @Override
    public void performDailyWork() {
        System.out.println("\nManager Responsibilities");
        System.out.println("- Allocate tasks");
        System.out.println("- Monitor progress");
        System.out.println("- Review team performance");
    }
}