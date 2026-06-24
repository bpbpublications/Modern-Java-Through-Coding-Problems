/**
 * Chapter 10: Multithreading and Concurrency - Thread LifeCycle
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * AirportCheckInSystem
 */
package com.learning.java.chapter10.ThreadLifeCycle;

import java.util.concurrent.atomic.AtomicInteger;

public class AirportCheckInSystem {

    static class CheckInCounter implements Runnable {
        private final int counterId;
        private final AtomicInteger passengersCleared; // track passengers per counter

        public CheckInCounter(int counterId, AtomicInteger passengersCleared) {
            this.counterId = counterId;
            this.passengersCleared = passengersCleared;
        }

        @Override
        public void run() {
            Thread currentThread = Thread.currentThread();
            System.out.println("[" + currentThread.getName() + "] Started processing passengers (Running state)");

            try {
                for (int i = 1; i <= 3; i++) { // simulate 3 passengers per counter
                    System.out.println("[" + currentThread.getName() + "] Processing Passenger #" + i);
                    Thread.sleep(2000); // simulate time to process
                    passengersCleared.incrementAndGet(); // increment count
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println("[" + currentThread.getName() + "] Finished all passengers (Terminated state)");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Runtime runtime = Runtime.getRuntime();
        System.out.println("**** Airport Check-in System Initializing ****");
        System.out.println("OS: " + System.getProperty("os.name") + " " + System.getProperty("os.version"));
        System.out.println("Available CPUs: " + runtime.availableProcessors());

        int numCounters = 3;
        AtomicInteger[] passengerCounters = new AtomicInteger[numCounters];
        Thread[] counterThreads = new Thread[numCounters];

        for (int i = 0; i < numCounters; i++) {
            passengerCounters[i] = new AtomicInteger(0);
            CheckInCounter counterTask = new CheckInCounter(i + 1, passengerCounters[i]);

            Thread t = new Thread(counterTask);
            t.setName("Counter-" + (i + 1));
            t.setPriority(Thread.NORM_PRIORITY + (i + 1)); // stagger priorities

            counterThreads[i] = t;
            System.out.println("[" + t.getName() + "] Created (New state)");
            t.start();
            System.out.println("[" + t.getName() + "] Started (Runnable → Running)");

            Thread.sleep(1000); // scheduler delay before next counter
        }

        // Wait for all counters to finish
        for (Thread t : counterThreads) {
            t.join();
        }

        System.out.println("\n--- Check-in Summary ---");
        for (int i = 0; i < numCounters; i++) {
            System.out.println("Counter-" + (i + 1) + " cleared " + passengerCounters[i].get() + " passengers.");
        }

        System.out.println("All counters have completed processing.");
    }
}
