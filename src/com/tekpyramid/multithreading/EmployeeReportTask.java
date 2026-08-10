package com.tekpyramid.multithreading;

public class EmployeeReportTask implements Runnable {

    @Override
    public void run() {

        System.out.println(
                "Employee report started"
        );

        System.out.println(
                "Current thread: "
                        + Thread.currentThread().getName()
        );

        System.out.println(
                "Employee report completed"
        );
    }
}