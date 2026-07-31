package com.tekpyramid.storage;

import com.tekpyramid.model.Employee;

import java.util.List;
import java.util.Map;

public class Storages {
    private Map<String, List<Employee>> activeStorage;

    public Map<String, List<Employee>> getActiveStorage() {
        return activeStorage;
    }
}
