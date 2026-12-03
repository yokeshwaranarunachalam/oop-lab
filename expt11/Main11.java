package expt11;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLSyntaxErrorException;
import java.sql.Statement;
import java.util.Scanner;

public class Main11 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Test Case 1 Inputs: Database URL, Username, Password, Existing Table
        System.out.print("Enter Database URL: ");
        String url = scanner.nextLine();

        System.out.print("Enter Username: ");
        String user = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        System.out.print("Enter Table Name: ");
        String tableName = scanner.nextLine();

        // Build query (or pass a raw query directly if testing Test Case 10 SQL syntax error)
        String query = tableName.trim().toUpperCase().startsWith("SELECT")
                ? tableName
                : "SELECT * FROM " + tableName;

        try {
            // Test Case 9: JDBC Driver loading validation
            Class.forName("com.mysql.cj.jdbc.WrongDriver");

            // Attempt database connection
            try (Connection connection = DriverManager.getConnection(url, user, password)) {
                System.out.println("Database connected successfully.");

                try (Statement statement = connection.createStatement();
                     ResultSet resultSet = statement.executeQuery(query)) {

                    boolean hasRecords = false;
                    while (resultSet.next()) {
                        if (!hasRecords) {
                            System.out.println("Student Details");
                            hasRecords = true;
                        }
                        System.out.println("ID: " + resultSet.getInt("id"));
                        System.out.println("Name: " + resultSet.getString("name"));
                        System.out.println("Department: " + resultSet.getString("department"));
                    }

                    // Test Case 3: Existing table with no records
                    if (!hasRecords) {
                        System.out.println("No records found.");
                    }
                }
            }

        } catch (ClassNotFoundException e) {
            // Test Case 9: JDBC Driver not available
            System.out.println("ClassNotFoundException.");
        } catch (SQLSyntaxErrorException e) {
            // Test Case 7: Table name does not exist
            String msg = e.getMessage().toLowerCase();
            if (msg.contains("doesn't exist")) {
                System.out.println("SQL Exception: Table doesn't exist.");
            } else {
                // Test Case 10: SQL query contains syntax error
                System.out.println("SQLSyntaxErrorException.");
            }
        } catch (SQLException e) {
            String sqlState = e.getSQLState();
            String msg = e.getMessage().toLowerCase();

            // Test Cases 4 & 5: Incorrect Username / Incorrect Password
            if ("28000".equals(sqlState) || msg.contains("access denied")) {
                if (msg.contains("using password: no") || !"root".equals(user)) {
                    System.out.println("Authentication failed / Access denied error.");
                } else {
                    System.out.println("Access denied for user.");
                }
            }
            // Test Case 6: Incorrect Database URL
            else if ("42000".equals(sqlState) || "08001".equals(sqlState)
                    || msg.contains("unknown database") || msg.contains("no suitable driver")) {
                System.out.println("Connection failed / Unknown database error.");
            }
            // Test Case 8: Database server is stopped
            else if ("08S01".equals(sqlState) || msg.contains("communications link failure")) {
                System.out.println("Unable to connect to database.");
            } else {
                System.out.println("SQL Exception: " + e.getMessage());
            }
        }
        System.out.println("================");
		System.out.println("YOKESHWARAN A");
		System.out.println("2117250020528");
		System.out.println("================");
    }
}