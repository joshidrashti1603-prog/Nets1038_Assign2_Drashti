package com.va.week6.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.va.week6.model.RegisterUser;

public class registerDAVO {
	
	private static final String DB_URL  =
			  "jdbc:mysql://127.0.0.1:3306/assign2?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";
			private static final String DB_USER = "appuser";
			private static final String DB_PASS = "class123";


//	private static final String DB_URL  = "jdbc:mysql://localhost:3306/assign2?serverTimezone=UTC";
//	private static final String DB_USER = "root";
//	private static final String DB_PASS = "your_mysql_password_here";


	private static final String INSERT_SQL =
		    "INSERT INTO RegisterUser (userID, Pass, fullName, country, zip, username, userEmail, preferredName, address) " +
		    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";


    public int registerUSER(RegisterUser u) throws ClassNotFoundException {
        int result = 0;
        Class.forName("com.mysql.cj.jdbc.Driver");

        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {

            // Bind all fields in exact order:
            ps.setString(1, u.getUserId());          // userID
            ps.setString(2, u.getPass());            // Pass
            ps.setString(3, u.getFullName());       // fullName
            ps.setString(4, u.getCountry());        // country
            ps.setString(5, u.getZip());            // zip
            ps.setString(6, u.getUsername());       // username
            ps.setString(7, u.getUserEmail());      // userEmail
            ps.setString(8, u.getPreferredName());  // preferredName
            ps.setString(9, u.getAddress());        // address

            System.out.println("Executing: " + ps);
            result = ps.executeUpdate();
        } catch (SQLException e) {
        	  throw new RuntimeException(e);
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
                while (t != null) { System.out.println("Cause: " + t); t = t.getCause(); }
            }
        }
    }
}
