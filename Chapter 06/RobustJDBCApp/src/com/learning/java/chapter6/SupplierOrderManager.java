/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - Robust JDBC Application
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Supplier Order Manager handling multiple transactions
 */
package com.learning.java.chapter6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SupplierOrderManager 
{

 private static final String DB_URL = "jdbc:sqlite:logistics.db";

 public void placeSupplierOrder(int supplierId, int hubId, String itemName, int quantity) 
 {
     Connection conn = null;

     String insertOrderSQL = "INSERT INTO supplier_orders (supplier_id, hub_id, item_name, quantity, order_date) VALUES (?, ?, ?, ?, CURRENT_TIMESTAMP)";
     String updateStockSQL = "UPDATE hub_inventory SET quantity = quantity + ? WHERE hub_id = ? AND item_name = ?";
     String insertLogSQL = "INSERT INTO order_log (hub_id, message, log_time) VALUES (?, ?, CURRENT_TIMESTAMP)";

     try 
     {
         conn = DriverManager.getConnection(DB_URL);
         System.out.println("[Tran] Transaction started");
         conn.setAutoCommit(false);

         System.out.println("[Insert] Insert into supplier_orders");
         try (PreparedStatement orderStmt = conn.prepareStatement(insertOrderSQL)) 
         {
             orderStmt.setInt(1, supplierId);
             orderStmt.setInt(2, hubId);
             orderStmt.setString(3, itemName);
             orderStmt.setInt(4, quantity);
             orderStmt.executeUpdate();
         }

         System.out.println("[Update]  Update stock inventory");
         try (PreparedStatement stockStmt = conn.prepareStatement(updateStockSQL)) {
             stockStmt.setInt(1, quantity);
             stockStmt.setInt(2, hubId);
             stockStmt.setString(3, itemName);
             int rows = stockStmt.executeUpdate();
             if (rows == 0) throw new SQLException("Inventory item not found");
         }

         // Insert log
         System.out.println("[Insert] Insert into logging system");
         try (PreparedStatement logStmt = conn.prepareStatement(insertLogSQL)) {
             String msg = "Order placed for " + quantity + " units of " + itemName;
             logStmt.setInt(1, hubId);
             logStmt.setString(2, msg);
             logStmt.executeUpdate();
         }

         conn.commit();
         System.out.println("[Tran] Transaction committed");
         System.out.println("Order placed and inventory updated successfully.");

     } catch (SQLException e) {
         if (conn != null) {
             try {
                 conn.rollback();
                 System.err.println("Transaction rolled back due to error: " + e.getMessage());
             } catch (SQLException rollbackEx) {
                 System.err.println("Rollback failed: " + rollbackEx.getMessage());
             }
         }
     } finally {
         try {
             if (conn != null) conn.setAutoCommit(true);
             if (conn != null) conn.close();
         } catch (SQLException ex) {
             System.err.println("Error during cleanup: " + ex.getMessage());
         }
     }
 }
} 
