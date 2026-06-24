/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - NoSQL Java Integration
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 */
package main.java.com.learning.java.chapter6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DuckDBFraudDetection {
    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection("jdbc:duckdb:");
             Statement stmt = conn.createStatement()) {

            // Create table
            stmt.execute("""
                CREATE TABLE transactions (
                    txn_id INTEGER,
                    user_id INTEGER,
                    amount DOUBLE,
                    txn_time TIMESTAMP,
                    location VARCHAR,
                    device_id VARCHAR
                )
            """);

            // Insert data
            stmt.execute("""
                INSERT INTO transactions VALUES
                (1, 101, 900.0,     '2025-08-03 10:00:00', 'Delhi',    'D1'),
                (2, 101, 950.0,     '2025-08-03 10:01:00', 'Delhi',    'D1'),
                (3, 101, 12000.0,   '2025-08-03 10:02:00', 'Delhi',    'D1'),
                (4, 102, 499.0,     '2025-08-03 11:10:00', 'Mumbai',   'M1'),
                (5, 102, 21000.0,   '2025-08-03 11:12:00', 'Mumbai',   'M1'),
                (6, 103, 199.0,     '2025-08-03 12:15:00', 'Kolkata',  'K1'),
                (7, 104, 1199.0,    '2025-08-03 12:15:00', 'Pune',     'K1')
            """);

            // Display all transactions
            System.out.println("All Transactions:");
            ResultSet allRs = stmt.executeQuery("SELECT * FROM transactions");
            while (allRs.next()) {
                System.out.printf("Txn ID: %d | User ID: %d | ₹%.2f | Time: %s | Location: %s | Device: %s\n",
                        allRs.getInt("txn_id"),
                        allRs.getInt("user_id"),
                        allRs.getDouble("amount"),
                        allRs.getString("txn_time"),
                        allRs.getString("location"),
                        allRs.getString("device_id"));
            }

            // Query for fraud detection
            String query = """
                SELECT user_id, COUNT(*) AS txn_count, MAX(amount) AS max_amount
                FROM transactions
                WHERE txn_time BETWEEN '2025-08-03 10:00:00' AND '2025-08-03 10:05:00'
                GROUP BY user_id
                HAVING txn_count >= 3 OR max_amount >= 10000
            """;

            ResultSet rs = stmt.executeQuery(query);

            System.out.println("\nSuspicious Transactions Detected:");
            while (rs.next()) {
                int userId = rs.getInt("user_id");
                int count = rs.getInt("txn_count");
                double maxAmount = rs.getDouble("max_amount");

                System.out.printf("User %d made %d transactions, max amount ₹%.2f\n", userId, count, maxAmount);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
