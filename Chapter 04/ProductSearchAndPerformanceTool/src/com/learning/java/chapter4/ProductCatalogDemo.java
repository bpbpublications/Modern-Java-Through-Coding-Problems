/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Product Search & Performance comparison
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Product Cataloge Demo
 */
package com.learning.java.chapter4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.NavigableMap;
import java.util.TreeMap;

public class ProductCatalogDemo {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>(List.of(
            new Product("Headphones", 2499, 4.4),
            new Product("Mouse", 799, 4.1),
            new Product("Monitor", 12499, 4.5),
            new Product("Keyboard", 1399, 4.3),
            new Product("Laptop Stand", 999, 4.0)
        ));

        System.out.println("Sorted by name (default):");
        Collections.sort(products);
        products.forEach(System.out::println);

        System.out.println("\nSorted by price (low to high):");
        products.sort(Comparator.comparingDouble(Product::getPrice));
        products.forEach(System.out::println);

        System.out.println("\nSorted by rating (high to low):");
        products.sort(Comparator.comparingDouble(Product::getRating).reversed());
        products.forEach(System.out::println);

        System.out.println("\nBinary search for 'Monitor':");
        Collections.sort(products); // must be sorted by name
        int index = Collections.binarySearch(products, new Product("Monitor", 0, 0));
        if (index >= 0) {
            System.out.println("Found: " + products.get(index));
        }

        System.out.println("\nProducts by price using TreeMap:");
        NavigableMap<Double, Product> priceMap = new TreeMap<>();
        for (Product p : products) {
            priceMap.put(p.getPrice(), p);
        }

        System.out.println("All products under ₹2000:");
        priceMap.headMap(2000.0, true).values().forEach(System.out::println);

        System.out.println("All products between ₹1000 and ₹5000:");
        priceMap.subMap(1000.0, true, 5000.0, true).values().forEach(System.out::println);
    }
}