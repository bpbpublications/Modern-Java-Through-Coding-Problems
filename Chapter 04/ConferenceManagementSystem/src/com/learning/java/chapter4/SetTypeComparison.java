/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Sets
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Set Type Comparison
 */
package com.learning.java.chapter4;

import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class SetTypeComparison {
    public static void main(String[] args) {
        List<Attendee> sample = List.of(
            new Attendee("Alex", "alexe@example.com"),
            new Attendee("Charlie", "charlie@example.com"),
            new Attendee("Gaurav", "gaurav@example.com"),
            new Attendee("Alex", "alexe@example.com") // duplicate
        );

        System.out.println("HashSet (no order):");
        Set<Attendee> hashSet = new HashSet<>(sample);
        printSet(hashSet);

        System.out.println("\nLinkedHashSet (insertion order):");
        Set<Attendee> linkedSet = new LinkedHashSet<>(sample);
        printSet(linkedSet);

        System.out.println("\nTreeSet (sorted by email):");
        Set<Attendee> treeSet = new TreeSet<>(Comparator.comparing(Attendee::getEmail));
        treeSet.addAll(sample);
        printSet(treeSet);
    }

    private static void printSet(Set<Attendee> set) {
        for (Attendee a : set) {
            System.out.println("- " + a);
        }
    }
}
