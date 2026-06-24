/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Food Order Management
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Chef Order
 */
package com.learning.java.chapter4;

public class ChefOrder implements Comparable<ChefOrder> {
    private final int orderId;
    private final String item;
    private final int priority; // Lower value = higher priority

    public ChefOrder(int orderId, String item, int priority) {
        this.orderId = orderId;
        this.item = item;
        this.priority = priority;
    }

    @Override
    public int compareTo(ChefOrder other) {
        return Integer.compare(this.priority, other.priority);
    }

    @Override
    public String toString() {
        return "ChefOrder#" + orderId + " [" + item + "] (Priority: " + priority + ")";
    }
}

