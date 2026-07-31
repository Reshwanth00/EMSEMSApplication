package com.tekpyramid.service;

import java.util.Map;

import com.tekpyramid.model.Employee;

public interface ReportService {

    int getTotalEmployeeCount();

    Map<String, Long> getStatusCounts();

    Map<String, Long> getDepartmentCounts();

    Map<String, Long> getEmployeeTypeCounts();

    Employee getHighestPaidEmployee();

    Employee getLowestPaidEmployee();

    double getAverageSalary();

    boolean hasEmployees();
}