package LabTwelve;

import java.sql.*;

public class JDBCInsertUpdateDemo {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/StudentDB";
        String username = "root";
        String password = "password";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            // INSERT
            statement.executeUpdate("INSERT INTO students (name, age, course) VALUES ('Frank', 21, 'Engineering')");
            System.out.println("Record inserted.");

            // UPDATE
            statement.executeUpdate("UPDATE students SET age = 23 WHERE name = 'Alice'");
            System.out.println("Record updated.");

            // DELETE
            statement.executeUpdate("DELETE FROM students WHERE name = 'Frank'");
            System.out.println("Record deleted.");

            statement.close();
            connection.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
