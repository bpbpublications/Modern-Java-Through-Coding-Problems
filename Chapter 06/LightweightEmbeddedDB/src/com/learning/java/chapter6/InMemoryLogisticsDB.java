/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - H2 database
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Using H2 In-Memory Database
 */
package com.learning.java.chapter6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class InMemoryLogisticsDB 
{
    private Connection connection = null;
    
    public Connection init() throws SQLException {
    	connection = DriverManager.getConnection("jdbc:h2:mem:logisticsdb;DB_CLOSE_DELAY=-1", "sa", "");
    	return connection;
    }


    public void setupDatabase() throws SQLException {
        try (Statement stmt = connection.createStatement()) {
            stmt.execute("""
                CREATE TABLE trucks (
                    truck_id INT PRIMARY KEY,
                    driver_name VARCHAR(100)
                );
            """);

            stmt.execute("""
                CREATE TABLE trips (
                    trip_id INT PRIMARY KEY,
                    truck_id INT,
                    distance_km DOUBLE,
                    status VARCHAR(50),
                    FOREIGN KEY (truck_id) REFERENCES trucks(truck_id)
                );
            """);
        }
    }

    public void insertSampleData() throws SQLException {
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

    public void displayLongTrips(double minDistance) throws SQLException {
        System.out.println("Trips over " + minDistance + " KM and In Progress:");
        String query = """
            SELECT t.trip_id, tr.driver_name, t.distance_km
            FROM trips t
            JOIN trucks tr ON t.truck_id = tr.truck_id
            WHERE t.distance_km > ? AND t.status = 'In Progress';
        """;

        try (PreparedStatement stmt = connection.prepareStatement(query)) {
            stmt.setDouble(1, minDistance);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                System.out.printf("Trip ID: %d | Driver: %s | Distance: %.2f km%n",
                        rs.getInt("trip_id"),
                        rs.getString("driver_name"),
                        rs.getDouble("distance_km"));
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


