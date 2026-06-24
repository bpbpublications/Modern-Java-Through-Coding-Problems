/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Food Order Management
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Advanced Order Manager
 */
package com.learning.java.chapter4;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.PriorityQueue;

public class AdvancedOrderManager {
    private final LinkedList<FoodOrder> dineInQueue;
    private final ArrayDeque<FoodOrder> onlineDeque;
    private final ArrayDeque<FoodOrder> undoStack;
    private final PriorityQueue<ChefOrder> chefQueue;

    public AdvancedOrderManager() {
        this.dineInQueue = new LinkedList<>();
        this.onlineDeque = new ArrayDeque<>();
        this.undoStack   = new ArrayDeque<>();
        this.chefQueue   = new PriorityQueue<>();
    }

    public void addDineInOrder(FoodOrder order) {
        dineInQueue.add(order);
    }

    public FoodOrder getNextDineInOrder() {
        return dineInQueue.poll();
    }

    public void addOnlineOrder(FoodOrder order, boolean urgent) {
        if (urgent) {
            onlineDeque.addFirst(order);
        } else {
            onlineDeque.addLast(order);
        }
    }

    public FoodOrder getNextOnlineOrder() {
        return onlineDeque.pollFirst();
    }

    public void pushUndoAction(FoodOrder order) {
        undoStack.push(order);
    }

    public FoodOrder popUndoAction() {
        return undoStack.poll();
    }

    public void addChefOrder(ChefOrder order) {
        chefQueue.offer(order);
    }

    public ChefOrder getNextChefOrder() {
        return chefQueue.poll();
    }
}
