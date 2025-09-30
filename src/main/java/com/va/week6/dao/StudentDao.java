package com.va.week6.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.va.week6.model.Student;

public class StudentDao {
  
	
	private static final String DB_URL  =
			  "jdbc:mysql://127.0.0.1:3306/week6?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";
			private static final String DB_USER = "appuser";
			private static final String DB_PASS = "class123";

//    private static final String DB_URL  = "jdbc:mysql://localhost:3306/week6?serverTimezone=UTC";
//    private static final String DB_USER = "root";
//    private static final String DB_PASS = "class123"; // <-- change to your MySQL password

    public int registerStudent(Student student) throws ClassNotFoundException {
        String SQL = "INSERT INTO student (first_name, last_name, grade) VALUES (?, ?, ?)";
        int result = 0;

        // load driver (not always required but safe)
        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             PreparedStatement ps = connection.prepareStatement(SQL)) {

            ps.setString(1, student.getFirstName());
            ps.setString(2, student.getLastName());
            ps.setString(3, student.getGrade());

            System.out.println("Executing SQL: " + ps);
            result = ps.executeUpdate();
        } catch (SQLException e) {
            printSQLException(e);
        }
        return result;
    }

    private void printSQLException(SQLException ex) {
        for (Throwable e : ex) {
            if (e instanceof SQLException) {
                e.printStackTrace(System.err);
                System.err.println("SQLState: " + ((SQLException) e).getSQLState());
                System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
                System.err.println("Message: " + e.getMessage());
                Throwable t = ex.getCause();
                while (t != null) {
                    System.out.println("Cause: " + t);
                    t = t.getCause();
                }
            }
        }
    }
}
