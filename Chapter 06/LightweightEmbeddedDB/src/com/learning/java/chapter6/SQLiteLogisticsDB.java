/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - SQLite Database
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Using SQLite Database
 */
package com.learning.java.chapter6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

public class SQLiteLogisticsDB 
{
    private static final String DB_URL = "jdbc:sqlite:logistics.db";
    private Connection connection = null;

    public Connection init() throws SQLException {
        connection = DriverManager.getConnection(DB_URL);
        return connection;
    }

    public void setupDatabase() throws SQLException {
        try (Statement stmt = connection.createStatement()) {
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS trucks (
                    truck_id INTEGER PRIMARY KEY,
                    driver_name TEXT NOT NULL
                );
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS trips (
                    trip_id INTEGER PRIMARY KEY,
                    truck_id INTEGER,
                    distance_km REAL,
                    status TEXT,
                    FOREIGN KEY (truck_id) REFERENCES trucks(truck_id)
                );
            """);

            stmt.execute("""
                CREATE TABLE IF NOT EXISTS fuel_logs (
                    fuel_id INTEGER PRIMARY KEY AUTOINCREMENT,
                    trip_id INTEGER,
                    fuel_used_liters REAL,
                    fuel_type TEXT,
                    logged_on TEXT,
                    FOREIGN KEY (trip_id) REFERENCES trips(trip_id)
                );
            """);
        }
    }

    public void insertSampleData() throws SQLException {
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM trucks")) {
            if (rs.next() && rs.getInt(1) > 0) return;
        }

        try (PreparedStatement truckStmt = connection.prepareStatement("INSERT INTO trucks VALUES (?, ?)")) {
            truckStmt.setInt(1, 101);
            truckStmt.setString(2, "Rahul");
            truckStmt.executeUpdate();

            truckStmt.setInt(1, 102);
            truckStmt.setString(2, "Gaurav");
            truckStmt.executeUpdate();
        }

        try (PreparedStatement tripStmt = connection.prepareStatement("INSERT INTO trips VALUES (?, ?, ?, ?)")) {
            tripStmt.setInt(1, 201);
            tripStmt.setInt(2, 101);
            tripStmt.setDouble(3, 320.5);
            tripStmt.setString(4, "In Progress");
            tripStmt.executeUpdate();

            tripStmt.setInt(1, 202);
            tripStmt.setInt(2, 101);
            tripStmt.setDouble(3, 180.0);
            tripStmt.setString(4, "Completed");
            tripStmt.executeUpdate();

            tripStmt.setInt(1, 203);
            tripStmt.setInt(2, 102);
            tripStmt.setDouble(3, 420.0);
            tripStmt.setString(4, "In Progress");
            tripStmt.executeUpdate();
        }
    }

    public void insertFuelLogs() throws SQLException {
        String sql = "INSERT INTO fuel_logs (trip_id, fuel_used_liters, fuel_type, logged_on) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, 201);
            pstmt.setDouble(2, 40.0);
            pstmt.setString(3, "Diesel");
            pstmt.setString(4, LocalDate.now().toString());
            pstmt.executeUpdate();

            pstmt.setInt(1, 202);
            pstmt.setDouble(2, 25.0);
            pstmt.setString(3, "Diesel");
            pstmt.setString(4, LocalDate.now().toString());
            pstmt.executeUpdate();

            pstmt.setInt(1, 203);
            pstmt.setDouble(2, 70.0);
            pstmt.setString(3, "Diesel");
            pstmt.setString(4, LocalDate.now().toString());
            pstmt.executeUpdate();
        }
    }

    public void displayFuelEfficiencyReport() throws SQLException {
        System.out.println("\nFuel Efficiency Report (km per liter):");

        String query = """
            SELECT t.trip_id, tr.driver_name, t.distance_km, f.fuel_used_liters,
                   ROUND(t.distance_km / f.fuel_used_liters, 2) AS efficiency
            FROM trips t
            JOIN trucks tr ON t.truck_id = tr.truck_id
            JOIN fuel_logs f ON t.trip_id = f.trip_id;
        """;

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                System.out.printf("Trip ID: %d | Driver: %s | Distance: %.1f km | Fuel: %.1f L | Efficiency: %.2f km/L%n",
                        rs.getInt("trip_id"),
                        rs.getString("driver_name"),
                        rs.getDouble("distance_km"),
                        rs.getDouble("fuel_used_liters"),
                        rs.getDouble("efficiency"));
            }
        }
    }

    public void displayDriverWiseDistance() throws SQLException {
        System.out.println("\nTotal Distance per Driver:");
        String query = """
            SELECT tr.driver_name, SUM(t.distance_km) AS total_km
            FROM trips t
            JOIN trucks tr ON t.truck_id = tr.truck_id
            GROUP BY tr.driver_name;
        """;

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                System.out.printf("Driver: %s | Total Distance: %.2f km%n",
                        rs.getString("driver_name"),
                        rs.getDouble("total_km"));
            }
        }
    }
}
