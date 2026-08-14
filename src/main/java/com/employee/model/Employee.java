package com.employee.model;

import java.sql.Date;

public class Employee {

    private int employeeId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private int age;
    private long identificationNumber;
    private int experienceYears;
    private double performanceRating;
    private double salary;
    private double bonus;
    private char gender;
    private boolean active;
    private String designation;
    private String department;
    private int departmentId;
    private String employmentType;
    private Date dateOfBirth;
    private Date joiningDate;
    private String address;
    private String remarks;
    private String managerName;

    public Employee() {
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setIdentificationNumber(long identificationNumber) {
        this.identificationNumber = identificationNumber;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

    public void setPerformanceRating(double performanceRating) {
        this.performanceRating = performanceRating;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public void setGender(char gender) {
        this.gender = gender;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public void setEmploymentType(String employmentType) {
        this.employmentType = employmentType;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void setJoiningDate(Date joiningDate) {
        this.joiningDate = joiningDate;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getAge() {
        return age;
    }

    public long getIdentificationNumber() {
        return identificationNumber;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public double getPerformanceRating() {
        return performanceRating;
    }

    public double getSalary() {
        return salary;
    }

    public double getBonus() {
        return bonus;
    }

    public char getGender() {
        return gender;
    }

    public boolean isActive() {
        return active;
    }

    public String getDesignation() {
        return designation;
    }

    public String getDepartment() {
        return department;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public String getEmploymentType() {
        return employmentType;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public Date getJoiningDate() {
        return joiningDate;
    }

    public String getAddress() {
        return address;
    }

    public String getRemarks() {
        return remarks;
    }

    public String getManagerName() {
        return managerName;
    }

    public Employee(int employeeId, String firstName, String lastName, String email, String phoneNumber, int age, long identificationNumber, int experienceYears, double performanceRating, double salary, double bonus, char gender, boolean active, String designation, String department, int departmentId, String employmentType, Date dateOfBirth, Date joiningDate, String address, String remarks, String managerName) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.age = age;
        this.identificationNumber = identificationNumber;
        this.experienceYears = experienceYears;
        this.performanceRating = performanceRating;
        this.salary = salary;
        this.bonus = bonus;
        this.gender = gender;
        this.active = active;
        this.designation = designation;
        this.department = department;
        this.departmentId = departmentId;
        this.employmentType = employmentType;
        this.dateOfBirth = dateOfBirth;
        this.joiningDate = joiningDate;
        this.address = address;
        this.remarks = remarks;
        this.managerName = managerName;
    }

}