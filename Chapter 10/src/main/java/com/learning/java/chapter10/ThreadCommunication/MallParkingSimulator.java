/**
 * Chapter 10: Multithreading and Concurrency - Synchronization
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Simulating a use case where a Mall has two gates.
 * Each gate has entry and exit point. Now different cars can either 
 * enter the mall through Gate1 or Gate2. Also they can exit from
 * any gate. 
 */
package com.learning.java.chapter10.ThreadCommunication;

public class MallParkingSimulator {
    public static void main(String[] args) throws InterruptedException {
        Gate gate1 = new Gate("Gate-1");
        Gate gate2 = new Gate("Gate-2");

        // Create car objects (simulating real cars)
        Car c1 = new Car("CAR-A");
        Car c2 = new Car("CAR-B");
        Car c3 = new Car("CAR-C");
        Car c4 = new Car("CAR-D");
        Car c5 = new Car("CAR-E");
        Car c6 = new Car("CAR-F");

        // Threads simulate car entry/exit
        Thread[] canEnterThreads = {
            new GateWorker(gate1, true, c1),   // CAR-A enters via Gate-1
            new GateWorker(gate1, true, c2),  // CAR-B enters via Gate-2
            new GateWorker(gate1, true, c3), // CAR-C exits via Gate-1
            new GateWorker(gate1, true, c4), // CAR-S exits via Gate-2
            new GateWorker(gate2, true, c5),  // CAR-E enters via Gate-1
            new GateWorker(gate2, true, c6)  // CAR-F enters via Gate-2
        };
        
        Thread[] canExitThreads = {
            new GateWorker(gate1, false, c5), // CAR-E exits via Gate-1
            new GateWorker(gate2, false, c1), // CAR-A exits via Gate-2
            new GateWorker(gate2, false, c2) // CAR-B exits via Gate-2
        };

        for (Thread t : canEnterThreads) {
        	t.start(); 
        	try { Thread.sleep(300); } catch (InterruptedException ignored) {}
        }
        for (Thread t : canExitThreads) {
        	t.start(); 
        	try { Thread.sleep(300); } catch (InterruptedException ignored) {}
        }
        
        // Wait for all threads to finish
        for (Thread t : canEnterThreads) {
            try { t.join(); } catch (InterruptedException ignored) {}
        }
        for (Thread t : canExitThreads) {
            try { t.join(); } catch (InterruptedException ignored) {}
        }

        System.out.println("\n******* Mall Parking Statistics *******");
        gate1.printGateStats();
        gate2.printGateStats();
        System.out.println("🏢 Total Cars Currently Inside Mall: " + MallParking.getTotalCarsInside());
        
    }
}