package com.learning.java.chapter2;

public class OrderItem {
    private final Product 	product;
    private final int 		quantity;

    public OrderItem(Product product, int quantity) 
    {
        if (quantity > product.getStock()) 
        {
            throw new IllegalArgumentException("Insufficient stock for product: " + product.getName());
        }
        this.product = product;
        this.quantity = quantity;

        // Reduce stock after placing order
        product.setStock(product.getStock() - quantity);
    }

    public double getItemTotal() {
    	// DRY principle: defined once and reused
        return product.getPrice() * quantity; 
    }

    public String getItemDescription() {
        return quantity + " x " + product.getName() + " @ ₹" + product.getPrice();
    }
}
