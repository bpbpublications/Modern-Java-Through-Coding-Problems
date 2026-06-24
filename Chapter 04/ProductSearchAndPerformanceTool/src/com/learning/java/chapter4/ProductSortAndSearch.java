package com.learning.java.chapter4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.NavigableMap;
import java.util.TreeMap;

public class ProductSortAndSearch {
    public static void main(String[] args) {
        List<Product> products = List.of(
            new Product("Laptop", 55000, 4.5),
            new Product("Phone", 30000, 4.2),
            new Product("Monitor", 12000, 4.1),
            new Product("Headphones", 2500, 3.8),
            new Product("Tablet", 20000, 4.0)
        );

        // Sort by name using Comparable
        System.out.println("--- Sorted by Name ---");
        List<Product> byName = new ArrayList<>(products);
        byName.sort(Comparator.comparing(Product::getName));
        byName.forEach(System.out::println);

        // Sort by price descending
        System.out.println("\n--- Sorted by Price (desc) ---");
        List<Product> byPrice = new ArrayList<>(products);
        byPrice.sort(Comparator.comparingDouble(Product::getPrice).reversed());
        byPrice.forEach(System.out::println);

        // Binary search for exact price (sorted required)
        System.out.println("\n--- Binary Search for ₹12000 ---");
        byPrice.sort(Comparator.comparingDouble(Product::getPrice)); // must be sorted
        int index = Collections.binarySearch(byPrice, new Product("", 12000, 0),
            Comparator.comparingDouble(Product::getPrice));
        if (index >= 0) {
            System.out.println("Found: " + byPrice.get(index));
        } else {
            System.out.println("Not found.");
        }

        // Use NavigableMap for range queries (e.g. ₹10,000 to ₹25,000)
        System.out.println("\n--- Products in ₹10,000–₹25,000 range ---");
        NavigableMap<Double, List<Product>> priceMap = new TreeMap<>();
        for (Product p : products) {
            priceMap.computeIfAbsent(p.getPrice(), k -> new ArrayList<>()).add(p);
        }
        priceMap.subMap(10000.0, true, 25000.0, true)
                .values()
                .forEach(list -> list.forEach(System.out::println));
    }
}
