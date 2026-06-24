/**
 * Chapter 10: Multithreading and Concurrency - Thread LifeCycle
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * PackageDeliverySystem
 */
package com.learning.java.chapter10.ThreadLifeCycle;

public class PackageDeliverySystem {

    static class DeliveryVehicle extends Thread {
        private final boolean failMidway;

        public DeliveryVehicle(String name, boolean failMidway) {
            super(name);
            this.failMidway = failMidway;
        }

        @Override
        public void run() {
            System.out.println("[" + getName() + "] Started deliveries....");

            try {
                for (int i = 1; i <= 5; i++) {
                    // Check if thread is interrupted
                    if (Thread.currentThread().isInterrupted()) {
                        System.out.println("[" + getName() + "] Detected interrupt! Stopping deliveries gracefully.");
                        break;
                    }

                    System.out.println("[" + getName() + "] Delivering package #" + i);

                    // Simulate delivery failure if flag is set
                    if (failMidway && i == 3) {
                        throw new RuntimeException("[" + getName() + "] Delivery vehicle breakdown!");
                    }

                    Thread.sleep(1000); // simulate delivery time

                    // Yield occasionally to simulate scheduler hint
                    if (i % 2 == 0) {
                        System.out.println("[" + getName() + "] Yielding to other vehicles...");
                        Thread.yield();
                    }
                }
            } catch (InterruptedException e) {
                System.out.println("[" + getName() + "] Interrupted during sleep! Cleaning up...");
                Thread.currentThread().interrupt(); // preserve interrupt status
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }

            System.out.println("[" + getName() + "] Finished deliveries (TERMINATED)");
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("**** Enhanced Package Delivery System Demo ****");

        // Normal termination
        DeliveryVehicle vehicle1 = new DeliveryVehicle("Vehicle-1", false);

        // Abnormal termination due to exception
        DeliveryVehicle vehicle2 = new DeliveryVehicle("Vehicle-2", true);

        // Daemon thread for monitoring (automatic termination)
        DeliveryVehicle monitorVehicle = new DeliveryVehicle("Monitor-Vehicle", false);
        monitorVehicle.setDaemon(true);

        // Start all threads
        vehicle1.start();
        vehicle2.start();
        monitorVehicle.start();

        System.out.println("Vehicle-1 state just after start: " + vehicle1.getState());
        System.out.println("Vehicle-2 state just after start: " + vehicle2.getState());

        // Wait for vehicle1 to finish before quality check
        vehicle1.join();
        System.out.println("[Main] Vehicle-1 completed deliveries. Starting Quality check....");

        // 5️⃣ Interrupt vehicle2 after 2 seconds (simulating emergency stop)
        Thread.sleep(2000);
        System.out.println("[Main] Emergency! Interrupting Vehicle-2....");
        vehicle2.interrupt();

        // Wait for vehicle2 to finish cleanup
        vehicle2.join();

        // 6️⃣ Thread states after completion
        System.out.println("Vehicle-1 state: " + vehicle1.getState());
        System.out.println("Vehicle-2 state: " + vehicle2.getState());
        System.out.println("Monitor-Vehicle alive? " + monitorVehicle.isAlive());

        // Attempt to restart terminated thread (IllegalThreadStateException)
        try {
            System.out.println("[Main] Attempting to restart Vehicle-1...");
            vehicle1.start();
        } catch (IllegalThreadStateException e) {
            System.out.println("[Main] Cannot restart Vehicle-1: " + e);
        }

        // Thread object still exists, can access properties
        System.out.println("[Main] Thread objects still accessible:");
        System.out.println(vehicle1.getName() + " priority: " + vehicle1.getPriority());
        System.out.println(vehicle2.getName() + " priority: " + vehicle2.getPriority());

        System.out.println("**** Demo Completed ****");
    }
}

