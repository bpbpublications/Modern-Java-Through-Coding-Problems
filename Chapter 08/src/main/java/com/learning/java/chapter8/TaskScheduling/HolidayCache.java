package com.learning.java.chapter8.TaskScheduling;

import java.time.LocalDate;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class HolidayCache {
    private static final Map<String, Holiday> CACHE = new ConcurrentHashMap<>();

    public static void loadInitialData() {
        CACHE.put("USNY", new Holiday("USNY-NYR", "New Year’s Day", "US", LocalDate.of(2025, 1, 1)));
        CACHE.put("USIN", new Holiday("USIN-INP", "Independence Day", "US", LocalDate.of(2025, 7, 4)));
        CACHE.put("USCH", new Holiday("USCH-CHY", "Christmas Day", "US", LocalDate.of(2025, 12, 25)));
        System.out.println("[HolidayCache] Loaded initial holidays:");

        for (Object holiday : CACHE.values()) {
            System.out.println(" - " + holiday);
        }
    }

    public static void evict() {
        CACHE.clear();
        System.out.println("[HolidayCache] Cache evicted at " + LocalDate.now());
    }

    public static void rebuild() {
        // Simulate rebuild with fresh data
        CACHE.put("USNY", new Holiday("USNY-NYR", "New Year’s Day", "US", LocalDate.of(2026, 1, 1)));
        CACHE.put("USIN", new Holiday("USIN-INP", "Independence Day", "US", LocalDate.of(2026, 7, 4)));
        CACHE.put("USCH", new Holiday("USCH-CHY", "Christmas Day", "US", LocalDate.of(2026, 12, 25)));
        System.out.println("[HolidayCache] Cache rebuilt with new data:");
        for (Object holiday : CACHE.values()) {
            System.out.println(" - " + holiday);
        }
    }
}