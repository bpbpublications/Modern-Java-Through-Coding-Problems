package com.learning.java.chapter4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionPerformanceTest {
    public static void main(String[] args) {
        int itemCount = 100_000;
        List<String> itemList = new ArrayList<>();
        Set<String> itemHashSet = new HashSet<>();
        Map<String, String> itemHashMap = new HashMap<>();

        // Insert items
        for (int i = 0; i < itemCount; i++) {
            String value = "Product-" + i;
            itemList.add(value);
            itemHashSet.add(value);
            itemHashMap.put(value, "Details-" + i);
        }

        String target = "Product-99999";

        // Measure List lookup time (ArrayList → Linear search)
        long t1 = System.nanoTime();
        boolean listResult = itemList.contains(target);
        long t2 = System.nanoTime();

        // Measure Set lookup time (HashSet → Hash-based lookup)
        boolean setResult = itemHashSet.contains(target);
        long t3 = System.nanoTime();

        // Measure Map key lookup time (HashMap → Hash-based key lookup)
        boolean mapResult = itemHashMap.containsKey(target);
        long t4 = System.nanoTime();

        System.out.println("List contains: " + listResult + " in " + (t2 - t1) + " ns");
        System.out.println("Set contains : " + setResult + " in " + (t3 - t2) + " ns");
        System.out.println("Map contains : " + mapResult + " in " + (t4 - t3) + " ns");
    }
}
