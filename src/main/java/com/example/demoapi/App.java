package com.example.demoapi;

import java.sql.*;

public class App {
    public static void main(String[] args) {
        String password = "Yash_Nani_2020";
        String url = "jdbc:postgresql://healthcare.c4vcw4ke2ipj.us-east-1.rds.amazonaws.com:5432/postgres?sslmode=verify-full&sslrootcert=/certs/global-bundle.pem";

        try (Connection conn = DriverManager.getConnection(url, "postgres", password);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT version()")) {
            if (rs.next()) {
                System.out.println(rs.getString(1));
            }
        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
