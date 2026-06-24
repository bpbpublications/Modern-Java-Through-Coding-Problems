/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - Robust JDBC Application
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 */
package com.learning.java.chapter6;

public class TestOracle {
    public static void main(String[] args) {
        try {
            // Load Oracle JDBC driver
            Class.forName("oracle.jdbc.driver.OracleDriver");

            System.out.println("Oracle Driver loaded successfully!");

        } catch (ClassNotFoundException e) {
            System.out.println("Oracle Driver not found!");
        }
    }
}