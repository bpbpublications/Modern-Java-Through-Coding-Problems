package com.learning.java.chapter4;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Food Order Management
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Order Queue Manager
 */
public class OrderQueueManager {
    private final Queue<FoodOrder> dineInQueue;
    private final Deque<FoodOrder> onlineOrderDeque;
    private final Deque<FoodOrder> undoStack;

    public OrderQueueManager() {
        // Using interfaces, concrete class shown here just for instantiation
        this.dineInQueue = new LinkedList<>();
        this.onlineOrderDeque = new LinkedList<>();
        this.undoStack = new LinkedList<>(); // Simulating stack using Deque
    }

    // Dine-in orders follow FIFO
    public void addDineInOrder(FoodOrder order) {
        dineInQueue.offer(order);
    }

    public FoodOrder processNextDineInOrder() {
        return dineInQueue.poll();
    }

    // Online orders can be urgent (front) or regular (back)
    public void addOnlineOrder(FoodOrder order, boolean urgent) {
        if (urgent) {
            onlineOrderDeque.addFirst(order);
        } else {
            onlineOrderDeque.addLast(order);
        }
    }

    public FoodOrder processNextOnlineOrder() {
        return onlineOrderDeque.pollFirst();
    }

    // Undo stack (LIFO) simulated using Deque
    public void pushUndoAction(FoodOrder order) {
        undoStack.push(order);
    }

    public FoodOrder undoLastAction() {
        return undoStack.pollFirst();
    }
}
