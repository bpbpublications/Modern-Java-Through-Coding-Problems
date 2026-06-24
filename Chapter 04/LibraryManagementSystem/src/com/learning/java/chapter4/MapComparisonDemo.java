/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Map
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Map comparison Demo
 */
package com.learning.java.chapter4;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapComparisonDemo {
    public static void main(String[] args) {
        Map<BookId, Book> sampleBooks = new LinkedHashMap<>();
        sampleBooks.put(new BookId("978-0134685991", 1), new Book("Effective Java", "Joshua Bloch", "Programming"));
        sampleBooks.put(new BookId("978-0596009205", 2), new Book("Head First Java", "Kathy Sierra", "Education"));
        sampleBooks.put(new BookId("978-0321356680", 1), new Book("Java Concurrency", "Brian Goetz", "Concurrency"));

        // HashMap - no order guarantee
        System.out.println("HashMap (no order):");
        Map<BookId, Book> hashMap = new HashMap<>(sampleBooks);
        printMap(hashMap);

        // LinkedHashMap - insertion order
        System.out.println("\nLinkedHashMap (insertion order):");
        Map<BookId, Book> linkedMap = new LinkedHashMap<>(sampleBooks);
        printMap(linkedMap);

        // TreeMap - sorted by BookId
        System.out.println("\nTreeMap (sorted order):");
        Map<BookId, Book> treeMap = new TreeMap<>(sampleBooks);
        printMap(treeMap);

        // Hashtable - synchronized legacy map
        System.out.println("\nHashtable (thread-safe, legacy):");
        Map<BookId, Book> hashtable = new Hashtable<>(sampleBooks);
        printMap(hashtable);
    }

    private static void printMap(Map<BookId, Book> map) {
        for (Map.Entry<BookId, Book> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }
    }
}

