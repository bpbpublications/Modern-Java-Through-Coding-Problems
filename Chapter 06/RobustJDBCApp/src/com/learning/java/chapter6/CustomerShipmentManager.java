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
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CustomerShipmentManager {

    public void initializeTable() {
        String sql = "CREATE TABLE IF NOT EXISTS customer_shipment (" +
                     "shipment_id INTEGER PRIMARY KEY AUTOINCREMENT," +
                     "customer_name TEXT NOT NULL," +
                     "destination TEXT NOT NULL," +
                     "status TEXT NOT NULL)";
        try (Connection conn = HikariCPDataSource.getDataSource().getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addShipment(CustomerShipment shipment) {
        String sql = "INSERT INTO customer_shipment (customer_name, destination, status) VALUES (?, ?, ?)";
        try (Connection conn = HikariCPDataSource.getDataSource().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, shipment.getCustomerName());
            pstmt.setString(2, shipment.getDestination());
            pstmt.setString(3, shipment.getStatus());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<CustomerShipment> getAllShipments() {
        List<CustomerShipment> shipments = new ArrayList<>();
        String sql = "SELECT * FROM customer_shipment";
        try (Connection conn = HikariCPDataSource.getDataSource().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                CustomerShipment shipment = new CustomerShipment(
                        rs.getInt("shipment_id"),
                        rs.getString("customer_name"),
                        rs.getString("destination"),
                        rs.getString("status")
                );
                shipments.add(shipment);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return shipments;
    }

    public void updateShipmentStatus(int shipmentId, String newStatus) {
        String sql = "UPDATE customer_shipment SET status = ? WHERE shipment_id = ?";
        try (Connection conn = HikariCPDataSource.getDataSource().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, newStatus);
            pstmt.setInt(2, shipmentId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteShipment(int shipmentId) {
        String sql = "DELETE FROM customer_shipment WHERE shipment_id = ?";
        try (Connection conn = HikariCPDataSource.getDataSource().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, shipmentId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void printShipments() {
        List<CustomerShipment> shipments = getAllShipments();
        shipments.forEach(System.out::println);
    }

    public static void main(String[] args) {
        CustomerShipmentManager manager = new CustomerShipmentManager();
        manager.initializeTable();

        manager.addShipment(new CustomerShipment("Arun", "Delhi", "Pending"));
        manager.addShipment(new CustomerShipment("Kavita", "Chennai", "Shipped"));
        manager.printShipments();

        manager.updateShipmentStatus(1, "Delivered");
        manager.deleteShipment(2);
        System.out.println("\nAfter update and delete:");
        manager.printShipments();
    }
}
