/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Food Order Management
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Food Order
 */
package com.learning.java.chapter4;

/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Food Order Management
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Food Order
 */
public class FoodOrder {
    private final int orderId;
    private final String customerName;
    private final String orderType; // "DineIn", "Online", etc.

    public FoodOrder(int orderId, String customerName, String orderType) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.orderType = orderType;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getOrderType() {
        return orderType;
    }

    @Override
    public String toString() {
        return "Order#" + orderId + " [" + orderType + "] for " + customerName;
    }
}
