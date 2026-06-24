package com.learning.java.chapter4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CollectionConversionExample {
    public static void main(String[] args) {
        // Create a list with duplicate values
        List<String> originalList = Arrays.asList("Apple", "Banana", "Apple", "Orange", "Banana");

        // Convert the list to a set to remove duplicates
        Set<String> uniqueSet = new HashSet<>(originalList);

        // Convert the set back to a list
        List<String> deduplicatedList = new ArrayList<>(uniqueSet);

        // Print the final list
        System.out.println("Deduplicated List: " + deduplicatedList);
    }
}
