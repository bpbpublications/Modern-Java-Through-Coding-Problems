/**
 * Chapter 10: Multithreading and Concurrency - Thread Communication
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * RunConnectionPoolManager
 */
package com.learning.java.chapter10.ThreadCommunication;

import java.sql.Connection;

public class RunConnectionPoolManager {
 public static void main(String[] args) {
     Runnable task = () -> {
         ConnectionPoolManager pool = ConnectionPoolManager.getInstance();
         try (Connection conn = pool.getConnection()) {
             System.out.println(Thread.currentThread().getName() + 
                 " obtained connection: " + conn);
             Thread.sleep(1000); // simulate query work
         } catch (Exception e) { e.printStackTrace(); }
     };

     // Simulate multiple threads accessing DB
     for (int i = 1; i <= 8; i++) {
         new Thread(task, "Worker-" + i).start();
     }
 }
}

