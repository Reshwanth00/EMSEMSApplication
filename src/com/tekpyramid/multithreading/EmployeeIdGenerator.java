package com.tekpyramid.multithreading;

public final class EmployeeIdGenerator {

    private static int nextId = 1;

    private EmployeeIdGenerator() {
    }

    public static synchronized String generateId() {

        return "EMP" + nextId++;
    }
}