package com.tekpyramid.model;

public abstract class Employee {

    private final String employeeId;

    private String employeeName;
    private int age;
    private String gender;
    private String email;
    private String mobileNumber;
    private String department;

    private final String employeeType;

    private double salary;

    private final String joiningDate;

    private String employmentStatus;

    protected Employee(
            String employeeId,
            String employeeName,
            int age,
            String gender,
            String email,
            String mobileNumber,
            String department,
            String employeeType,
            double salary,
            String joiningDate,
            String employmentStatus) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.age = age;
        this.gender = gender;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.department = department;
        this.employeeType = employeeType;
        this.salary = salary;
        this.joiningDate = joiningDate;
        this.employmentStatus = employmentStatus;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getEmail() {
        return email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getDepartment() {
        return department;
    }

    public String getEmployeeType() {
        return employeeType;
    }

    public double getSalary() {
        return salary;
    }

    public String getJoiningDate() {
        return joiningDate;
    }

    public String getEmploymentStatus() {
        return employmentStatus;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setEmploymentStatus(String employmentStatus) {
        this.employmentStatus = employmentStatus;
    }

    public abstract void performDailyWork();

    public void displayDetails() {

        System.out.println("\n========== EMPLOYEE DETAILS ==========");
        System.out.println("Employee ID       : " + employeeId);
        System.out.println("Name              : " + employeeName);
        System.out.println("Age               : " + age);
        System.out.println("Gender            : " + gender);
        System.out.println("Email             : " + email);
        System.out.println("Mobile Number     : " + mobileNumber);
        System.out.println("Department        : " + department);
        System.out.println("Employee Type     : " + employeeType);
        System.out.println("Salary            : " + salary);
        System.out.println("Joining Date      : " + joiningDate);
        System.out.println("Employment Status : " + employmentStatus);
        System.out.println("======================================");
    }
}