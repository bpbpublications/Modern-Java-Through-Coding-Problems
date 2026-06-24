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
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class HubInventoryManager 
{

    private static final String DB_URL = "jdbc:sqlite:logistics.db";

    public static void main(String[] args) 
    {
    	System.out.println("**** Managing Inventory Hub in a Logistics System ****");
        createInventoryTable();

        List<InventoryItem> items = List.of(
            new InventoryItem(0, "HubA", "Books", 150),
            new InventoryItem(0, "HubA", "Tape", 50),
            new InventoryItem(0, "HubB", "Bottles", 80)
        );
        // CRUD using PreparedStatement
        insertInventoryItemsBatch(items);
        updateItemQuantity("HubA", "Boxes", 180);
        List<InventoryItem> allItems = getAllInventory();
        allItems.forEach(System.out::println);
    }

    private static void createInventoryTable() {
        String sql = "CREATE TABLE IF NOT EXISTS inventory (" +
                     "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                     "hub_name TEXT NOT NULL," +
                     "item_name TEXT NOT NULL," +
                     "quantity INTEGER NOT NULL)";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void insertInventoryItemsBatch(List<InventoryItem> items) {
        String sql = "INSERT INTO inventory (hub_name, item_name, quantity) VALUES (?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) 
        {
        	// PreparedStatement in a Loop
            for (InventoryItem item : items) {
                pstmt.setString(1, item.getHubName());
                pstmt.setString(2, item.getItemName());
                pstmt.setInt(3, item.getQuantity());
                pstmt.addBatch();
            }

            pstmt.executeBatch();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void updateItemQuantity(String hubName, String itemName, int newQuantity) {
        String sql = "UPDATE inventory SET quantity = ? WHERE hub_name = ? AND item_name = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, newQuantity);
            pstmt.setString(2, hubName);
            pstmt.setString(3, itemName);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static List<InventoryItem> getAllInventory() {
        String sql = "SELECT * FROM inventory";
        List<InventoryItem> items = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
        	// Retrieving values from ResultSet
            while (rs.next()) {
                InventoryItem item = new InventoryItem(
                    rs.getInt("id"),
                    rs.getString("hub_name"),
                    rs.getString("item_name"),
                    rs.getInt("quantity")
                );
                items.add(item);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return items;
    }
}
