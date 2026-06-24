/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Product Search & Performance comparison
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Product PoJo
 */
package com.learning.java.chapter4;

public class Product implements Comparable<Product> {
    private String name;
    private double price;
    private double rating;

    public Product(String name, double price, double rating) {
        this.name = name;
        this.price = price;
        this.rating = rating;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public double getRating() { return rating; }

    @Override
    public int compareTo(Product other) {
        return this.name.compareToIgnoreCase(other.name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product other = (Product) o;
        return name.equalsIgnoreCase(other.name);
    }

    @Override
    public int hashCode() {
        return name.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return String.format("%s | ₹%.2f | ⭐%.1f", name, price, rating);
    }
}
