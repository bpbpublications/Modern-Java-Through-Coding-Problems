package com.learning.java.chapter8.TaskScheduling;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class FXCurrencyRateCacheRefresher 
{
    public static void main(String[] args) {
        FXCurrencyRateCache cache = new FXCurrencyRateCache();

        // Create a scheduled thread pool with 2 threads
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

        // Schedule cache refresh at fixed rate (every 5 seconds, starting after 1 second)
        scheduler.scheduleAtFixedRate(
                cache::refreshRates,   // Task
                1,                     // Initial delay
                5,                     // Period
                TimeUnit.SECONDS);

        // Schedule another task to read cache periodically
        scheduler.scheduleAtFixedRate(() -> {
            System.out.printf("[%s] Reading cache: USD→INR=%.2f, EUR→INR=%.2f%n",
                    Thread.currentThread().getName(),
                    cache.getUsdToInr(),
                    cache.getEurToInr());
        }, 2, 5, TimeUnit.SECONDS);

        // Let the demo run for 20 seconds then shut down gracefully
        scheduler.schedule(() -> {
            System.out.println("Shutting down scheduler...");
            scheduler.shutdown();
            try {
                if (!scheduler.awaitTermination(3, TimeUnit.SECONDS)) {
                    System.out.println("Forcing shutdown...");
                    scheduler.shutdownNow();
                }
            } catch (InterruptedException e) {
                scheduler.shutdownNow();
            }
        }, 20, TimeUnit.SECONDS);
    }
}