/**
 * Chapter 10: Multithreading and Concurrency - Advance Locking Mechanism
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * MultiAssetClassAccruedInterestEngine
 */
package com.learning.java.chapter10.AdvanceLockingMechanism;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class MultiAssetClassAccruedInterestEngine {
	public static void main(String[] args) throws InterruptedException, ExecutionException {

		 System.out.println("Starting MultiAsset Class Accrued Interest Engine");
        // Create instruments for each asset class
        AssetClass gsac = new AssetClass("Bonds-GSAC", List.of(
                new Instrument("GSAC-1", 1_000_000, 0.05, 2),
                new Instrument("GSAC-2", 800_000, 0.05, 2)
        ));

        AssetClass corporate = new AssetClass("Bonds-Corporate", List.of(
                new Instrument("Corporate-1", 500_000, 0.045, 2),
                new Instrument("Corporate-2", 700_000, 0.045, 2)
        ));

        AssetClass agency = new AssetClass("Bonds-Agency", List.of(
                new Instrument("Agency-1", 600_000, 0.04, 2),
                new Instrument("Agency-2", 650_000, 0.04, 2)
        ));

        AssetClass indexed = new AssetClass("Bonds-Indexed", List.of(
                new Instrument("Indexed-1", 750_000, 0.035, 2),
                new Instrument("Indexed-2", 700_000, 0.035, 2)
        ));

        AssetClass mbs = new AssetClass("SPRD-MBS", List.of(
                new Instrument("MBS-1", 1_200_000, 0.05, 2),
                new Instrument("MBS-2", 1_100_000, 0.05, 2)
        ));

        AssetClass abs = new AssetClass("SPRD-ABS", List.of(
                new Instrument("ABS-1", 900_000, 0.045, 2),
                new Instrument("ABS-2", 850_000, 0.045, 2)
        ));

        AssetClass cdo = new AssetClass("SPRD-CDO", List.of(
                new Instrument("CDO-1", 950_000, 0.05, 2),
                new Instrument("CDO-2", 1_000_000, 0.05, 2)
        ));

        AssetClass clo = new AssetClass("SPRD-CLO", List.of(
                new Instrument("CLO-1", 800_000, 0.04, 2),
                new Instrument("CLO-2", 850_000, 0.04, 2)
        ));

        // Combine all instruments
        List<Instrument> allInstruments = new ArrayList<>();
        for (AssetClass ac : List.of(gsac, corporate, agency, indexed, mbs, abs, cdo, clo)) {
            allInstruments.addAll(ac.getInstruments());
        }

        // Fixed thread pool smaller than total instruments
        ExecutorService executor = Executors.newFixedThreadPool(4);
        System.out.println("=== Initial Accrued Interest Calculation ===");
        // Submit all Tasks
        List<Future<String>> futures = new ArrayList<>();
        for (Instrument instr : allInstruments) {
            futures.add(executor.submit(new AccruedInterestTask(instr)));
        }

        // Retrieve results
        for (Future<String> f : futures) {
            System.out.println(f.get());
        }

        
     // Scheduled executor to recalculate periodically
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);
        
        Runnable scheduledTask = () -> {
            System.out.println("\n=== Scheduled Recalculation Start ===");
            List<Future<String>> scheduledFutures = new ArrayList<>();
            for (Instrument instr : allInstruments) {
                scheduledFutures.add(executor.submit(new AccruedInterestTask(instr)));
            }
            for (Future<String> f : scheduledFutures) {
                try {
                    System.out.println(f.get());
                } catch (InterruptedException | ExecutionException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("=== Scheduled Recalculation End ===\n");
        };

        // Schedule every 10 seconds (for demo; in real-world could be daily)
        scheduler.scheduleAtFixedRate(scheduledTask, 5, 10, TimeUnit.SECONDS);      
        
        // Keep main thread alive for demo
        Thread.sleep(30_000); // 30 seconds demo
        
        // Graceful shutdown
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);       
        scheduler.shutdown();
        scheduler.awaitTermination(1, TimeUnit.MINUTES);
        System.out.println("Shutdown MultiAsset Class Accrued Interest Engine");
    }
}
