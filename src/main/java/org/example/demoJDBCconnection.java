
package org.example;

import java.sql.*;

public class demoJDBCconnection {

    public static void main(String[] args) {

        // Read Environment Variables
        String host = System.getenv("DB_HOST");
        String port = System.getenv("DB_PORT");
        String database = System.getenv("DB_NAME");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        // JDBC URL
        String url = "jdbc:mysql://" + host + ":" + port + "/" + database;

        // SQL Query
        String query = "SELECT * FROM gitcredentials";

        try (
                // Establish connection
                Connection con = DriverManager.getConnection(
                        url, user, password
                );

                Statement stmt = con.createStatement();

                ResultSet rs = stmt.executeQuery(query)
        ) {

            System.out.println("Database Connected Successfully!");

            System.out.println("\n========== GIT CREDENTIALS TABLE ==========");

            System.out.printf(
                    "%-5s %-15s %-15s %-15s%n",
                    "ID", "NAME", "USERNAME", "PASSWORD"
            );

            System.out.println("-----------------------------------------------");

            // Display table records
            while (rs.next()) {

                System.out.printf(
                        "%-5d %-15s %-15s %-15s%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("username"),
                        rs.getString("password")
                );
            }

            System.out.println("-----------------------------------------------");
            System.out.println("Records displayed successfully!");

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();
        }
    }
}
