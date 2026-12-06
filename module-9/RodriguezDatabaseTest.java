/*
 * Author: Jose Rodriguez
 * Date: December 6, 2026
 * Course: CSD420 - Advanced Java Programming
 * Assignment: Module 9.2
 * Description: Tests MySQL database connectivity
 * and retrieves records using JDBC.
 */

import java.sql.*;
import java.io.Console;

public class RodriguezDatabaseTest {

    /**
     * Connects to MySQL and displays address records.
     */
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/databasedb";
        String user = "student1";

        Console console = System.console();
        String password = new String(
            console.readPassword("Database password: ")
        );

        String sql = "SELECT * FROM address33";

        try (Connection connection =
                 DriverManager.getConnection(url, user, password);
             Statement statement = connection.createStatement();
             ResultSet rs = statement.executeQuery(sql)) {

            System.out.println("MySQL connection successful!");
            System.out.println("Database: databasedb");
            System.out.println("User: student1");
            System.out.println("\nAddress Records:");
            System.out.println("-------------------------");

            int count = 0;

            while (rs.next()) {
                System.out.printf(
                    "%d | %s | %s | %s | %s | %s | %s%n",
                    rs.getInt("ID"),
                    rs.getString("LASTNAME"),
                    rs.getString("FIRSTNAME"),
                    rs.getString("STREET"),
                    rs.getString("CITY"),
                    rs.getString("STATE"),
                    rs.getString("ZIP")
                );

                count++;
            }

            System.out.println("\nTotal records: " + count);
            System.out.println("Database test: "
                + (count == 3 ? "PASS" : "FAIL"));

        } catch (SQLException e) {
            System.out.println("Database test: FAIL");
            System.out.println(e.getMessage());
        }
    }
}
