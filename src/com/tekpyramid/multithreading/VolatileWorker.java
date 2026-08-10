package com.tekpyramid.multithreading;

public class VolatileWorker implements Runnable {

    private volatile boolean running = true;

    public void stopWorker() {

        running = false;
    }

    @Override
    public void run() {

        while (running) {

            try {

                Thread.sleep(100);

            } catch (InterruptedException e) {

                System.out.println(
                        "Volatile worker interrupted."
                );

                Thread.currentThread().interrupt();

                break;
            }
        }

        System.out.println(
                "Worker stopped | thread="
                        + Thread.currentThread().getName()
        );
    }
}