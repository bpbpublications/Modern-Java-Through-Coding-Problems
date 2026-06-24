/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Food Order Management
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Food Order Manager
 */
package com.learning.java.chapter4;

public class RunOrderManager {
    public static void main(String[] args) {
        OrderQueueManager manager = new OrderQueueManager();

        // Add dine-in orders
        manager.addDineInOrder(new FoodOrder(101, "Gaurav", "DineIn"));
        manager.addDineInOrder(new FoodOrder(102, "Rahul", "DineIn"));

        // Add online orders
        manager.addOnlineOrder(new FoodOrder(201, "Shreya", "Online"), false);
        manager.addOnlineOrder(new FoodOrder(202, "Ashvika", "Online"), true); // Urgent
        
        // Simulate mistake: Added wrong order
        FoodOrder wrongOrder = new FoodOrder(999, "Unknown", "DineIn");
        manager.addDineInOrder(wrongOrder);
        manager.pushUndoAction(wrongOrder); // Track for undo
        
        // Simulate another mistake in online order
        FoodOrder duplicateOnline = new FoodOrder(202, "Ashvika", "Online"); // duplicate
        manager.addOnlineOrder(duplicateOnline, false);
        manager.pushUndoAction(duplicateOnline);

        System.out.println("\n**** Food Order Management System ****");
        System.out.println("Processing Dine-In Orders:");
        System.out.println(manager.processNextDineInOrder());
        System.out.println(manager.processNextDineInOrder());

        System.out.println("\nProcessing Online Orders:");
        System.out.println(manager.processNextOnlineOrder());
        System.out.println(manager.processNextOnlineOrder());

        System.out.println("\nUndoing Last Two Mistakes:");
        System.out.println("Undo: " + manager.undoLastAction()); // Undo duplicate
        System.out.println("Undo: " + manager.undoLastAction()); // Undo wrong order
    }
}

