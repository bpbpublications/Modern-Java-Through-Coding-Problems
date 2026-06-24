package com.learning.java.chapter2;

import java.util.ArrayList;
import java.util.List;

//Order.java is central class, keeps logic clean (KISS), reusable (DRY)
public class Order {
    private final List<OrderItem> items = new ArrayList<>();

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public double getTotalAmount() 
    {
    	// DRY principle: used stream based sum to avoid repeated for-loops
        return items.stream().mapToDouble(OrderItem::getItemTotal).sum();
    }

    public void printInvoice() 
    {
        System.out.println("----- Invoice -----");
        for (OrderItem item : items) {
            System.out.println(item.getItemDescription());
        }
        System.out.println("Total: ₹" + getTotalAmount());
    }
}
