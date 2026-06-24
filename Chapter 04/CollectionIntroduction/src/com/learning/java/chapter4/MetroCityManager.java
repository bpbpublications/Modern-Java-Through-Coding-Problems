/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Intro
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Metro City Manager
 */
package com.learning.java.chapter4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.SortedSet;
import java.util.TreeSet;

public class MetroCityManager {
    public static void main(String[] args) {
        // Generic collection interface used
        Collection<String> metroCollection = new LinkedList<>();
        metroCollection.add("DELHI");
        metroCollection.add("BOMBAY");     // To be renamed to MUMBAI
        metroCollection.add("MADRAS");     // To be renamed to CHENNAI
        metroCollection.add("CALCUTTA");   // To be renamed to KOLKATA
        metroCollection.add("BANGALORE");
        metroCollection.add("AHMEDABAD");
        metroCollection.add("PUNE");

        
        // Traversing using for  loop
        System.out.println("Initial list of Metro cities:");
        for (String city : metroCollection) {
            System.out.println("- " + city);
        }

        // Rename outdated cities using ListIterator
        // Safe cast: metroCollection is a LinkedList, which implements List
        standardizeCityNames((List<String>) metroCollection);

        System.out.println("List after standardization:");
        metroCollection.forEach(System.out::println);
        
        // Remove specific city using Iterator and remove method
        filter(metroCollection, "AHMEDABAD");

        // Remove specific city using removeIf()
        metroCollection.removeIf(city -> city.equalsIgnoreCase("Pune"));        

        // Traversal using modern forEach() with lambda
        System.out.println("Final list of Metro cities:");
        metroCollection.forEach(city -> System.out.println("- " + city));

        // Conversion constructors examples
        List<String> cityList = new ArrayList<>(metroCollection);    // Convert to ArrayList
        SortedSet<String> citySet = new TreeSet<>(metroCollection); // Convert to TreeSet

        System.out.println("As List: " + cityList);
        System.out.println("As Sorted Set: " + citySet);
    }

    // Traversing cities using ListIterator and rename
    static void standardizeCityNames(List<String> cities) 
    {
        ListIterator<String> iterator = cities.listIterator();
        while (iterator.hasNext()) {
            String city = iterator.next();
            switch (city) {
                case "BOMBAY" -> iterator.set("MUMBAI");
                case "MADRAS" -> iterator.set("CHENNAI");
                case "CALCUTTA" -> iterator.set("KOLKATA");
                case "BANGALORE" -> iterator.set("BENGALURU");
            }
        }
    }

    // Generic method to remove a city
    static void filter(Collection<?> c, String cityToRemove) {
        for (Iterator<?> it = c.iterator(); it.hasNext(); ) {
            Object obj = it.next();
            if (obj.equals(cityToRemove)) {
                it.remove();	// Safe removal during iteration (fail-fast compliant)
                System.out.println(cityToRemove+ " removed Successfully");
            }
        }
    }
}
