package com.employee.dao;

import com.employee.config.DatabaseConfig;
import com.employee.model.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmployeeDAOImpl implements EmployeeDAO {

    @Override
    public int create(Employee employee) {

        String sql = """
                INSERT INTO employee (
                    first_name,
                    last_name,
                    email,
                    phone_number,
                    age,
                    identification_number,
                    experience_years,
                    performance_rating,
                    salary,
                    bonus,
                    gender,
                    designation,
                    department,
                    department_id,
                    employment_type,
                    date_of_birth,
                    joining_date,
                    address,
                    remarks,
                    manager_name
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (
                Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(
                                sql,
                                Statement.RETURN_GENERATED_KEYS
                        )
        ) {

            statement.setString(1, employee.getFirstName());
            statement.setString(2, employee.getLastName());
            statement.setString(3, employee.getEmail());
            statement.setString(4, employee.getPhoneNumber());
            statement.setInt(5, employee.getAge());
            statement.setLong(6, employee.getIdentificationNumber());
            statement.setInt(7, employee.getExperienceYears());
            statement.setDouble(8, employee.getPerformanceRating());
            statement.setDouble(9, employee.getSalary());
            statement.setDouble(10, employee.getBonus());
            statement.setString(11, String.valueOf(employee.getGender()));
            statement.setString(12, employee.getDesignation());
            statement.setString(13, employee.getDepartment());
            statement.setInt(14, employee.getDepartmentId());
            statement.setString(15, employee.getEmploymentType());
            statement.setDate(16, employee.getDateOfBirth());
            statement.setDate(17, employee.getJoiningDate());
            statement.setString(18, employee.getAddress());
            statement.setString(19, employee.getRemarks());
            statement.setString(20, employee.getManagerName());

            int rows = statement.executeUpdate();

            if (rows == 0) {
                return 0;
            }

            try (ResultSet resultSet =
                         statement.getGeneratedKeys()) {

                if (resultSet.next()) {
                    return resultSet.getInt(1);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to create employee", e);
        }

        return 0;
    }

    @Override
    public Optional<Employee> findById(int employeeId) {

        String sql = """
            SELECT *
            FROM employee
            WHERE employee_id = ?
            """;

        try (
                Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, employeeId);

            try (ResultSet rs = statement.executeQuery()) {

                if (rs.next()) {
                    return Optional.of(mapEmployee(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Failed to find employee",
                    e
            );
        }

        return Optional.empty();
    }


    private Employee mapEmployee(ResultSet rs)
            throws SQLException {

        Employee employee = new Employee();

        employee.setEmployeeId(
                rs.getInt("employee_id")
        );

        employee.setFirstName(
                rs.getString("first_name")
        );

        employee.setLastName(
                rs.getString("last_name")
        );

        employee.setEmail(
                rs.getString("email")
        );

        employee.setPhoneNumber(
                rs.getString("phone_number")
        );

        employee.setAge(
                rs.getInt("age")
        );

        employee.setIdentificationNumber(
                rs.getLong("identification_number")
        );

        employee.setExperienceYears(
                rs.getInt("experience_years")
        );

        employee.setPerformanceRating(
                rs.getDouble("performance_rating")
        );

        employee.setSalary(
                rs.getDouble("salary")
        );

        employee.setBonus(
                rs.getDouble("bonus")
        );

        employee.setGender(
                rs.getString("gender").charAt(0)
        );

        employee.setActive(
                rs.getBoolean("active")
        );

        employee.setDesignation(
                rs.getString("designation")
        );

        employee.setDepartment(
                rs.getString("department")
        );

        employee.setDepartmentId(
                rs.getInt("department_id")
        );

        employee.setEmploymentType(
                rs.getString("employment_type")
        );

        employee.setDateOfBirth(
                rs.getDate("date_of_birth")
        );

        employee.setJoiningDate(
                rs.getDate("joining_date")
        );

        employee.setAddress(
                rs.getString("address")
        );

        employee.setRemarks(
                rs.getString("remarks")
        );

        employee.setManagerName(
                rs.getString("manager_name")
        );

        return employee;
    }

    @Override
    public List<Employee> findAll(int page, int pageSize) {

        String sql = """
            SELECT *
            FROM employee
            ORDER BY employee_id
            LIMIT ? OFFSET ?
            """;

        List<Employee> employees = new ArrayList<>();

        int offset = (page - 1) * pageSize;

        try (
                Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, pageSize);
            statement.setInt(2, offset);

            try (ResultSet rs = statement.executeQuery()) {

                while (rs.next()) {
                    employees.add(mapEmployee(rs));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Failed to fetch employees",
                    e
            );
        }

        return employees;
    }

    @Override
    public int getTotalEmployees() {

        String sql = "SELECT COUNT(*) FROM employee";

        try (
                Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql);
                ResultSet rs = statement.executeQuery()
        ) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Failed to count employees",
                    e
            );
        }

        return 0;
    }

    @Override
    public boolean update(Employee employee) {

        String sql = """
            UPDATE employee
            SET
                first_name = ?,
                last_name = ?,
                email = ?,
                phone_number = ?,
                age = ?,
                experience_years = ?,
                performance_rating = ?,
                salary = ?,
                bonus = ?,
                designation = ?,
                department = ?,
                employment_type = ?
            WHERE employee_id = ?
            """;

        try (
                Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setString(1, employee.getFirstName());
            statement.setString(2, employee.getLastName());
            statement.setString(3, employee.getEmail());
            statement.setString(4, employee.getPhoneNumber());
            statement.setInt(5, employee.getAge());
            statement.setInt(6, employee.getExperienceYears());
            statement.setDouble(
                    7,
                    employee.getPerformanceRating()
            );
            statement.setDouble(8, employee.getSalary());
            statement.setDouble(9, employee.getBonus());
            statement.setString(10, employee.getDesignation());
            statement.setString(11, employee.getDepartment());
            statement.setString(
                    12,
                    employee.getEmploymentType()
            );
            statement.setInt(
                    13,
                    employee.getEmployeeId()
            );

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Failed to update employee",
                    e
            );
        }
    }

    @Override
    public boolean delete(int employeeId) {

        String sql =
                "DELETE FROM employee WHERE employee_id = ?";

        try (
                Connection connection = DatabaseConfig.getConnection();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {

            statement.setInt(1, employeeId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Failed to delete employee",
                    e
            );
        }
    }
}