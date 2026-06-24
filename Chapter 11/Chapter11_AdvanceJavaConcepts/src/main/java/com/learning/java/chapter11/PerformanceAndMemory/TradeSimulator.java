package com.learning.java.chapter11.PerformanceAndMemory;

import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;

public class TradeSimulator {

    private static final Random   random = new Random();
    private static final String[] symbols = {"AAPL", "GOOG", "AMZN", "TSLA", "MSFT"};
    private static final int PRESSURE_STEP = 1000; // how often to spike heap

    // Count total trades processed across all threads
    private static final AtomicLong totalTrades = new AtomicLong(0);

    public static void main(String[] args) {
        System.out.println("---- Starting Stock Trading Simulation with GC Stats ----");

        ExecutorService executor = Executors.newFixedThreadPool(6);
        List<CompletableFuture<Void>> futures = new ArrayList<>();

        long simulationStart = System.currentTimeMillis();

        // Start multiple trading streams
        for (int i = 0; i < 8; i++) {
            CompletableFuture<Void> future = CompletableFuture.runAsync(
                    TradeSimulator::runTradingStream, executor);
            futures.add(future);
        }

        // Wait for all streams to finish
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        long simulationEnd = System.currentTimeMillis();

        executor.shutdown();
        System.out.println("--------Simulation Finished--------");

        // Print final summary
        System.out.println("-------- Simulation Summary --------");
        System.out.printf("Total Trades Processed: %d%n", totalTrades.get());
        System.out.printf("Total Time Taken: %.2f seconds%n",
                (simulationEnd - simulationStart) / 1000.0);
        System.out.printf("Average Time per Trade: %.4f ms%n",
                (simulationEnd - simulationStart) / (double) totalTrades.get());

        // Print GC summary
        printGCStats();
    }

    private static void runTradingStream() {
        long startTime, endTime;
        int tradesPerStream = 5_000_000; // high GC pressure
        List<byte[]> tempStorage = new ArrayList<>();
        for (int i = 1; i <= tradesPerStream; i++) {
            startTime = System.nanoTime();
            Trade trade = generateRandomTrade();
            processTrade(trade);
            
            // Increase heap pressure by allocating large arrays periodically
            if (i % PRESSURE_STEP == 0) {
                // ~1MB per array, adjust as needed for effect and available memory
                tempStorage.add(new byte[100_000 + random.nextInt(250_000)]);
            }
            
            // Occasionally clear the storage to drop references and force GC sweeps
            if (i % (PRESSURE_STEP * 50) == 0) {
                tempStorage.clear();
            }
            
            endTime = System.nanoTime();
            totalTrades.incrementAndGet();

            // Print memory + timing stats periodically
            if (i % 5_000_000 == 0) { // every 5000k trades
                printMemoryStats("TradeStream-" + Thread.currentThread().getId());
                double batchTimeMs = (endTime - startTime) / 1e6 * 100_000;
                String spikeMarker = batchTimeMs > 100 ? "GC Spike!" : "";
                System.out.printf("Processed 5000k trades in %.2f ms %s%n",batchTimeMs, spikeMarker);                       
            }
        }
    }

    private static Trade generateRandomTrade() {
        String symbol = symbols[random.nextInt(symbols.length)];
        double price = 100 + random.nextDouble() * 900; // 100 → 1000
        int qty = 1 + random.nextInt(1000);
        return new Trade(symbol, price, qty);
    }

    private static void processTrade(Trade trade) {
        // Lightweight processing
        if (trade.getQuantity() % 1000 == 0) {
            //System.out.println("Processing: " + trade);
        }
    }

    private static void printMemoryStats(String label) {
        Runtime runtime = Runtime.getRuntime();
        long used = runtime.totalMemory() - runtime.freeMemory();
        long free = runtime.freeMemory();
        long total = runtime.totalMemory();
        long max = runtime.maxMemory();

        // Visualize heap usage with simple ASCII bar
        int barLength = 50;
        int usedBars = (int) ((double) used / max * barLength);
        StringBuilder bar = new StringBuilder();
        for (int i = 0; i < usedBars; i++) bar.append("█");
        for (int i = usedBars; i < barLength; i++) bar.append(" ");

        System.out.printf("[%s] Used: %.2f MB | Free: %.2f MB | Total: %.2f MB | Max: %.2f MB | %s%n",
                label,
                used / 1e6,
                free / 1e6,
                total / 1e6,
                max / 1e6,
                bar.toString());
    }

    private static void printGCStats() {
        System.out.println("---- GC Information ----");
        List<GarbageCollectorMXBean> gcBeans = ManagementFactory.getGarbageCollectorMXBeans();
        for (GarbageCollectorMXBean gcBean : gcBeans) {
            System.out.printf("GC Name: %s | Collections: %d | Total Collection Time: %d ms%n",
                    gcBean.getName(),
                    gcBean.getCollectionCount(),
                    gcBean.getCollectionTime());
        }
    }
}
