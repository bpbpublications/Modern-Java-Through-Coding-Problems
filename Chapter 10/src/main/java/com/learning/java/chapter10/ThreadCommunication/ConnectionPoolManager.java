/**
 * Chapter 10: Multithreading and Concurrency - Thread Communication
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * ConnectionPoolManager
 */
package com.learning.java.chapter10.ThreadCommunication;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConnectionPoolManager {
	 private static volatile ConnectionPoolManager singletonInstance;
	 private final List<Connection> connectionPool = new ArrayList<>();
	 private static final int POOL_SIZE = 4;

	 private static final String URL = "jdbc:h2:mem:testdb";
	 private static final String USER = "sa";
	 private static final String PASSWORD = "";

	 // Private constructor
	 private ConnectionPoolManager() {
	     System.out.println("Initializing connection pool of size: "+ POOL_SIZE);
	     try {
	         for (int i = 0; i < POOL_SIZE; i++) {
	             connectionPool.add(createConnection());
	         }
	     } catch (SQLException e) {
	         throw new RuntimeException("Failed to initialize pool", e);
	     }
	 }

	 // Thread-safe Singleton using Double-Checked Locking
	 public static ConnectionPoolManager getInstance() {
	     if (singletonInstance == null) {
	         synchronized (ConnectionPoolManager.class) {
	             if (singletonInstance == null) {
	                 singletonInstance = new ConnectionPoolManager();
	             }
	         }
	     }
	     return singletonInstance;
	 }

	 // Get a connection from the pool
	 public synchronized Connection getConnection() throws InterruptedException {
	     while (connectionPool.isEmpty()) {
	         System.out.println("All connections busy. Waiting....");
	         wait(); // wait for a released connection
	     }
	     Connection conn = connectionPool.remove(0);
	     System.out.println("Connection allocated. Available: " + connectionPool.size());
	     return conn;
	 }

	 // Return connection to pool
	 public synchronized void releaseConnection(Connection conn) {
	     connectionPool.add(conn);
	     System.out.println("Connection returned. Available: " + connectionPool.size());
	     notifyAll();
	 }

	 // Create a new connection
	 private Connection createConnection() throws SQLException {
	     return DriverManager.getConnection(URL, USER, PASSWORD);
	 }
	}

