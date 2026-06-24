/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Task Dispatching System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Task Logger
 */
package com.learning.java.chapter4;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public class TaskLogger {
    private final Queue<String> logQueue = new ConcurrentLinkedQueue<>();

    public void log(String message) {
        logQueue.offer(message);
    }

    public void printLogs() {
        System.out.println("\n--- Task Logs ---");
        logQueue.forEach(System.out::println);
    }
}
