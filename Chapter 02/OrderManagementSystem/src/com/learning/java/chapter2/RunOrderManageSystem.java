package com.learning.java.chapter2;

// Simple entry point, nothing extra (YAGNI)
public class RunOrderManageSystem {
    public static void main(String[] args) 
    {
        Product pen 	= new Product("Pen",  80, 10);
        Product copy 	= new Product("Copy", 150, 5);

        Order order = new Order();

        try 
        {
            OrderItem item1 = new OrderItem(pen, 3);
            OrderItem item2 = new OrderItem(copy, 2);

            order.addItem(item1);
            order.addItem(item2);

            order.printInvoice();

            // Show remaining stock after order
            System.out.println("\nRemaining stock:");
            System.out.println(pen.getName() + ": " + pen.getStock());
            System.out.println(copy.getName() + ": " + copy.getStock());

        } catch (IllegalArgumentException ex) {
            System.out.println("Error placing order: " + ex.getMessage());
        }
    }
}
