package com.tekpyramid.model;


public class Tester extends Employee {

    public Tester(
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
                "Tester",
                salary,
                joiningDate,
                employmentStatus
        );
    }

    @Override
    public void performDailyWork() {
        System.out.println("\nTester Responsibilities");
        System.out.println("- Prepare test cases");
        System.out.println("- Execute tests");
        System.out.println("- Report defects");
    }
}