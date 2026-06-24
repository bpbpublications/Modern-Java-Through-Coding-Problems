/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Food Order Management
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Advanced Food Order Manager
 */
package com.learning.java.chapter4;

public class RunAdvancedOrderManager {
    public static void main(String[] args) {
        AdvancedOrderManager manager = new AdvancedOrderManager();

        manager.addDineInOrder(new FoodOrder(301, "James", "DineIn"));
        manager.addOnlineOrder(new FoodOrder(401, "Frank", "Online"), true);
        manager.pushUndoAction(new FoodOrder(999, "UndoItem", "Undo"));

        manager.addChefOrder(new ChefOrder(1, "Pizza", 3));
        manager.addChefOrder(new ChefOrder(2, "Salad", 2));
        manager.addChefOrder(new ChefOrder(3, "Soup", 1));
        manager.addChefOrder(new ChefOrder(4, "Desserts", 4));
        manager.addChefOrder(new ChefOrder(5, "Starters", 2));

        System.out.println("\n**** Food Order Management System V2****");
        System.out.println("---- Dine-In Processing ----");
        System.out.println("Next Dine-In: " + manager.getNextDineInOrder());
        System.out.println("\n---- Online Processing ----");
        System.out.println("Next Online: " + manager.getNextOnlineOrder());
        System.out.println("\n---- Undo Operation ----");
        System.out.println("Undo Last: " + manager.popUndoAction());

        System.out.println("\nProcessing Chef Orders by Priority:");
        ChefOrder nextOrder;
        while ((nextOrder = manager.getNextChefOrder()) != null) {
            System.out.println(nextOrder);
        }
    }
}
