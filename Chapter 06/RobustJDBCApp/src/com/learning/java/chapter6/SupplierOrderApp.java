/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - Robust JDBC Application
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description: Supplier Order Application
 */
package com.learning.java.chapter6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class SupplierOrderApp 
{
    public static void main(String[] args) 
    {
    	System.out.println("**** Managing Supplier Orders in a Logistics System ****");
        initializeDatabase();
        SupplierOrderManager manager = new SupplierOrderManager();
        manager.placeSupplierOrder(201, 1, "Steel Rods", 100);
    }

    private static void initializeDatabase() 
    {
        try (Connection conn = DriverManager.getConnection("jdbc:sqlite:logistics.db"))
        {
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("CREATE TABLE IF NOT EXISTS supplier_orders (id INTEGER PRIMARY KEY AUTOINCREMENT, supplier_id INTEGER, hub_id INTEGER, item_name TEXT, quantity INTEGER, order_date TEXT)");
                stmt.execute("CREATE TABLE IF NOT EXISTS hub_inventory (hub_id INTEGER, item_name TEXT, quantity INTEGER, PRIMARY KEY(hub_id, item_name))");
                stmt.execute("CREATE TABLE IF NOT EXISTS order_log (id INTEGER PRIMARY KEY AUTOINCREMENT, hub_id INTEGER, message TEXT, log_time TEXT)");
                stmt.executeUpdate("INSERT OR IGNORE INTO hub_inventory (hub_id, item_name, quantity) VALUES (1, 'Steel Rods', 500)");
            }
        } catch (SQLException e) {
            System.err.println("Database init error: " + e.getMessage());
        }
    }
}