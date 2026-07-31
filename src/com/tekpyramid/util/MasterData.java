package com.tekpyramid.util;

import java.util.List;

public final class MasterData {

    public static final List<String> DEPARTMENTS = List.of(
            "Software Development",
            "Quality Assurance (QA)",
            "Human Resources (HR)",
            "Project Management"
    );

    public static final List<String> EMPLOYEE_TYPES = List.of(
            "Developer",
            "Tester",
            "HR Executive",
            "Manager"
    );

    public static final List<String> GENDERS = List.of(
            "Male",
            "Female",
            "Other"
    );

    public static final List<String> STATUSES = List.of(
            "Active",
            "Inactive",
            "Suspended"
    );

    private MasterData() {
    }
}