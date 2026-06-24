package com.learning.java.chapter4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionPerformanceBenchmark {
    private static final int ITEM_COUNT = 100_000;
    private static final String TARGET = "Item-" + (ITEM_COUNT - 1);

    // Data structure: Map<Structure, Map<Operation, TimeTaken>>
    private static final Map<String, Map<String, Long>> results = new LinkedHashMap<>();

    public static void main(String[] args) {
        System.out.println("== ArrayList Benchmark ==");
        benchmarkList(new ArrayList<>(), "ArrayList");

        System.out.println("\n== HashSet Benchmark ==");
        benchmarkSet(new HashSet<>(), "HashSet");

        System.out.println("\n== HashMap Benchmark ==");
        benchmarkMap(new HashMap<>(), "HashMap");

        printComparisonSummary();
    }

    private static void record(String structure, String operation, long time) {
        results.computeIfAbsent(structure, k -> new LinkedHashMap<>())
               .put(operation, time);
    }

    private static void benchmarkList(List<String> list, String label) {
        long start, end;

        // Insert
        start = System.nanoTime();
        for (int i = 0; i < ITEM_COUNT; i++) list.add("Item-" + i);
        end = System.nanoTime();
        long insert = end - start;
        System.out.println("Insert time: " + insert + " ns");
        record(label, "Insert", insert);

        // Search
        start = System.nanoTime();
        boolean found = list.contains(TARGET);
        end = System.nanoTime();
        long search = end - start;
        System.out.println("Search time: " + search + " ns | Found: " + found);
        record(label, "Search", search);

        // Remove
        start = System.nanoTime();
        list.remove(TARGET);
        end = System.nanoTime();
        long remove = end - start;
        System.out.println("Remove time: " + remove + " ns");
        record(label, "Remove", remove);

        // Iterate
        start = System.nanoTime();
        for (String s : list) {}
        end = System.nanoTime();
        long iterate = end - start;
        System.out.println("Iteration time: " + iterate + " ns");
        record(label, "Iterate", iterate);
    }

    private static void benchmarkSet(Set<String> set, String label) {
        long start, end;

        // Insert
        start = System.nanoTime();
        for (int i = 0; i < ITEM_COUNT; i++) set.add("Item-" + i);
        end = System.nanoTime();
        long insert = end - start;
        System.out.println("Insert time: " + insert + " ns");
        record(label, "Insert", insert);

        // Search
        start = System.nanoTime();
        boolean found = set.contains(TARGET);
        end = System.nanoTime();
        long search = end - start;
        System.out.println("Search time: " + search + " ns | Found: " + found);
        record(label, "Search", search);

        // Remove
        start = System.nanoTime();
        set.remove(TARGET);
        end = System.nanoTime();
        long remove = end - start;
        System.out.println("Remove time: " + remove + " ns");
        record(label, "Remove", remove);

        // Iterate
        start = System.nanoTime();
        for (String s : set) {}
        end = System.nanoTime();
        long iterate = end - start;
        System.out.println("Iteration time: " + iterate + " ns");
        record(label, "Iterate", iterate);
    }

    private static void benchmarkMap(Map<String, String> map, String label) {
        long start, end;

        // Insert
        start = System.nanoTime();
        for (int i = 0; i < ITEM_COUNT; i++) {
            String key = "Item-" + i;
            map.put(key, "Value-" + i);
        }
        end = System.nanoTime();
        long insert = end - start;
        System.out.println("Insert time: " + insert + " ns");
        record(label, "Insert", insert);

        // Search
        start = System.nanoTime();
        boolean found = map.containsKey(TARGET);
        end = System.nanoTime();
        long search = end - start;
        System.out.println("Search time: " + search + " ns | Found: " + found);
        record(label, "Search", search);

        // Remove
        start = System.nanoTime();
        map.remove(TARGET);
        end = System.nanoTime();
        long remove = end - start;
        System.out.println("Remove time: " + remove + " ns");
        record(label, "Remove", remove);

        // Iterate (keys)
        start = System.nanoTime();
        for (String key : map.keySet()) {}
        end = System.nanoTime();
        long iterate = end - start;
        System.out.println("Iteration time: " + iterate + " ns");
        record(label, "Iterate", iterate);
    }

    private static void printComparisonSummary() {
        System.out.println("\n======================");
        System.out.println("📊 Performance Summary");
        System.out.println("======================");

        // Header
        System.out.printf("%-12s %-15s %-15s %-15s %-15s%n", "Structure", "Insert (ns)", "Search (ns)", "Remove (ns)", "Iterate (ns)");

        for (Map.Entry<String, Map<String, Long>> entry : results.entrySet()) {
            Map<String, Long> ops = entry.getValue();
            System.out.printf("%-12s %-15d %-15d %-15d %-15d%n",
                    entry.getKey(),
                    ops.get("Insert"),
                    ops.get("Search"),
                    ops.get("Remove"),
                    ops.get("Iterate")
            );
        }

        // Highlight best for each operation
        System.out.println("\n Best Performer (Lowest Time):");
        String[] ops = {"Insert", "Search", "Remove", "Iterate"};
        for (String op : ops) {
            String best = "";
            long min = Long.MAX_VALUE;
            for (var e : results.entrySet()) {
                long t = e.getValue().get(op);
                if (t < min) {
                    min = t;
                    best = e.getKey();
                }
            }
            System.out.println("- " + op + ": " + best + " (" + min + " ns)");
        }
    }
}