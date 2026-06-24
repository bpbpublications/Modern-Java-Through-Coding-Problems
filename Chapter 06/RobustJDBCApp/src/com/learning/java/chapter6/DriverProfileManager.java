/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - Robust JDBC Application
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 */
package com.learning.java.chapter6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DriverProfileManager 
{
    private static final String DB_URL = "jdbc:sqlite:logistics.db";

    public void initializeDatabase() 
    {
        String createTableSQL = """
            CREATE TABLE IF NOT EXISTS drivers (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                licenseNumber TEXT UNIQUE NOT NULL,
                experienceYears INTEGER
            );
        """;

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement())
        {
            stmt.execute(createTableSQL);
            System.out.println("Driver table initialized.");

        } catch (SQLException e) {
            System.err.println("Database initialization failed: " + e.getMessage());
        }
    }

    public void insertDriver(String name, String licenseNumber, int experienceYears) {
        String insertSQL = String.format("""
            INSERT INTO drivers (name, licenseNumber, experienceYears)
            VALUES ('%s', '%s', %d);
        """, name, licenseNumber, experienceYears);

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(insertSQL);
            System.out.println("Inserted driver: " + name);

        } catch (SQLException e) {
            System.err.println("Insert failed: " + e.getMessage());
        }
    }

    public void readAllDrivers() {
        String querySQL = "SELECT * FROM drivers";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(querySQL)) {

            System.out.println("Driver List:");
            while (rs.next()) {
                System.out.printf("- ID: %d, Name: %s, License: %s, Experience: %d years%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("licenseNumber"),
                        rs.getInt("experienceYears"));
            }

        } catch (SQLException e) {
            System.err.println("Read failed: " + e.getMessage());
        }
    }

    public void updateExperience(String licenseNumber, int newYears) {
        String updateSQL = String.format("""
            UPDATE drivers SET experienceYears = %d
            WHERE licenseNumber = '%s';
        """, newYears, licenseNumber);

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {

            int rows = stmt.executeUpdate(updateSQL);
            System.out.println("Updated " + rows + " driver(s).");

        } catch (SQLException e) {
            System.err.println("Update failed: " + e.getMessage());
        }
    }

    public void deleteDriver(String licenseNumber) {
        String deleteSQL = String.format("""
            DELETE FROM drivers WHERE licenseNumber = '%s';
        """, licenseNumber);

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {

            int rows = stmt.executeUpdate(deleteSQL);
            System.out.println("Deleted " + rows + " driver(s).");

        } catch (SQLException e) {
            System.err.println("Delete failed: " + e.getMessage());
        }
    }
}

