import java.sql.*;

public class EmployeeCRUD {

    static String url = "jdbc:mysql://localhost:3306/employee_training_db";
    static String username = "root";
    static String password = "root@123";


    public static void main(String[] args) {

        // CREATE
        createEmployee(
                "Reshwanth",
                "Kumar",
                "reshwanth@gmail.com",
                "9876543210",
                25,
                123456789,
                2,
                4.50,
                50000,
                5000,
                'M',
                "Java Developer",
                "IT",
                1,
                "FULL_TIME",
                Date.valueOf("2001-01-15"),
                Date.valueOf("2025-01-01"),
                "Hyderabad",
                "Good employee",
                "Manager"
        );


        // READ
        System.out.println("\n========== EMPLOYEES ==========");

        readEmployees();


        // UPDATE
        System.out.println("\n========== UPDATE ==========");

        updateEmployee(
                1,
                "Reshwanth Kumar",
                "reshwanth@gmail.com",
                70000
        );


        // READ AFTER UPDATE
        System.out.println("\n========== AFTER UPDATE ==========");

        readEmployees();


        // DELETE
        System.out.println("\n========== DELETE ==========");

        deleteEmployee(1);


        // READ AFTER DELETE
        System.out.println("\n========== AFTER DELETE ==========");

        readEmployees();
    }


    static void createEmployee(
            String firstName,
            String lastName,
            String email,
            String phoneNumber,
            int age,
            long identificationNumber,
            int experienceYears,
            double performanceRating,
            double salary,
            double bonus,
            char gender,
            String designation,
            String department,
            int departmentId,
            String employmentType,
            Date dateOfBirth,
            Date joiningDate,
            String address,
            String remarks,
            String managerName
    ) {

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


        try {

            Connection connection =
                    DriverManager.getConnection(
                            url,
                            username,
                            password
                    );

            PreparedStatement statement =
                    connection.prepareStatement(sql);


            statement.setString(1, firstName);
            statement.setString(2, lastName);
            statement.setString(3, email);
            statement.setString(4, phoneNumber);
            statement.setInt(5, age);
            statement.setLong(6, identificationNumber);
            statement.setInt(7, experienceYears);
            statement.setDouble(8, performanceRating);
            statement.setDouble(9, salary);
            statement.setDouble(10, bonus);
            statement.setString(11, String.valueOf(gender));
            statement.setString(12, designation);
            statement.setString(13, department);
            statement.setInt(14, departmentId);
            statement.setString(15, employmentType);
            statement.setDate(16, dateOfBirth);
            statement.setDate(17, joiningDate);
            statement.setString(18, address);
            statement.setString(19, remarks);
            statement.setString(20, managerName);


            int rows = statement.executeUpdate();

            System.out.println(
                    rows + " employee inserted successfully."
            );


            statement.close();
            connection.close();


        } catch (SQLException e) {

            e.printStackTrace();

        }
    }


    static void readEmployees() {

        String sql = """
                SELECT
                    employee_id,
                    first_name,
                    last_name,
                    email,
                    phone_number,
                    age,
                    experience_years,
                    performance_rating,
                    salary,
                    bonus,
                    gender,
                    active,
                    designation,
                    department,
                    department_id,
                    employment_type,
                    date_of_birth,
                    joining_date
                FROM employee
                """;


        try {

            Connection connection =
                    DriverManager.getConnection(
                            url,
                            username,
                            password
                    );

            Statement statement =
                    connection.createStatement();

            ResultSet resultSet =
                    statement.executeQuery(sql);


            while (resultSet.next()) {

                int employeeId =
                        resultSet.getInt("employee_id");

                String firstName =
                        resultSet.getString("first_name");

                String lastName =
                        resultSet.getString("last_name");

                String email =
                        resultSet.getString("email");

                String phoneNumber =
                        resultSet.getString("phone_number");

                int age =
                        resultSet.getInt("age");

                int experienceYears =
                        resultSet.getInt("experience_years");

                double performanceRating =
                        resultSet.getDouble("performance_rating");

                double salary =
                        resultSet.getDouble("salary");

                double bonus =
                        resultSet.getDouble("bonus");

                String gender =
                        resultSet.getString("gender");

                boolean active =
                        resultSet.getBoolean("active");

                String designation =
                        resultSet.getString("designation");

                String department =
                        resultSet.getString("department");

                int departmentId =
                        resultSet.getInt("department_id");

                String employmentType =
                        resultSet.getString("employment_type");

                Date dateOfBirth =
                        resultSet.getDate("date_of_birth");

                Date joiningDate =
                        resultSet.getDate("joining_date");


                System.out.println("--------------------------------");

                System.out.println(
                        "ID: " + employeeId
                );

                System.out.println(
                        "Name: " + firstName + " " + lastName
                );

                System.out.println(
                        "Email: " + email
                );

                System.out.println(
                        "Phone: " + phoneNumber
                );

                System.out.println(
                        "Age: " + age
                );

                System.out.println(
                        "Experience: " + experienceYears
                );

                System.out.println(
                        "Performance: " + performanceRating
                );

                System.out.println(
                        "Salary: " + salary
                );

                System.out.println(
                        "Bonus: " + bonus
                );

                System.out.println(
                        "Gender: " + gender
                );

                System.out.println(
                        "Active: " + active
                );

                System.out.println(
                        "Designation: " + designation
                );

                System.out.println(
                        "Department: " + department
                );

                System.out.println(
                        "Department ID: " + departmentId
                );

                System.out.println(
                        "Employment Type: " + employmentType
                );

                System.out.println(
                        "Date of Birth: " + dateOfBirth
                );

                System.out.println(
                        "Joining Date: " + joiningDate
                );
            }


            resultSet.close();
            statement.close();
            connection.close();


        } catch (SQLException e) {

            e.printStackTrace();

        }
    }


    // =========================================================
    // UPDATE
    // =========================================================

    static void updateEmployee(
            int employeeId,
            String firstName,
            String email,
            double salary
    ) {

        String sql = """
                UPDATE employee
                SET
                    first_name = ?,
                    email = ?,
                    salary = ?
                WHERE employee_id = ?
                """;


        try {

            Connection connection =
                    DriverManager.getConnection(
                            url,
                            username,
                            password
                    );

            PreparedStatement statement =
                    connection.prepareStatement(sql);


            statement.setString(1, firstName);
            statement.setString(2, email);
            statement.setDouble(3, salary);
            statement.setInt(4, employeeId);


            int rows =
                    statement.executeUpdate();


            System.out.println(
                    rows + " employee updated successfully."
            );


            statement.close();
            connection.close();


        } catch (SQLException e) {

            e.printStackTrace();

        }
    }


    // =========================================================
    // DELETE
    // =========================================================

    static void deleteEmployee(int employeeId) {

        String sql =
                "DELETE FROM employee WHERE employee_id = ?";


        try {

            Connection connection =
                    DriverManager.getConnection(
                            url,
                            username,
                            password
                    );

            PreparedStatement statement =
                    connection.prepareStatement(sql);


            statement.setInt(1, employeeId);


            int rows =
                    statement.executeUpdate();


            System.out.println(
                    rows + " employee deleted successfully."
            );


            statement.close();
            connection.close();


        } catch (SQLException e) {

            e.printStackTrace();

        }
    }
}