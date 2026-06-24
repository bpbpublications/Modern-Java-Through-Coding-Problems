package com.learning.java.chapter2;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
        System.out.println(p.getName() + " added to cart.");
    }

    public double getTotalAmount() {
        return products.stream().mapToDouble(p -> p.getPrice()).sum();
    }
}
