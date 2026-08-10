package com.tekpyramid.multithreading;

public class LifecycleReportThread extends Thread {

    @Override
    public void run() {

        System.out.println(
                "Lifecycle run() thread: "
                        + Thread.currentThread().getName()
        );

        try {

            Thread.sleep(500);

        } catch (InterruptedException e) {

            System.out.println(
                    "Lifecycle thread interrupted."
            );

            Thread.currentThread().interrupt();
        }
    }
}