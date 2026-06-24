/**
 * Chapter 10: Multithreading and Concurrency - Thread Communication
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Gate PoJo
 */
package com.learning.java.chapter10.ThreadCommunication;

public class Gate {
    private final String gateName;
    private int carsEntered = 0;
    private int carsExited = 0;

    public Gate(String gateName) {
        this.gateName = gateName;
    }

    // Entry booth operation — uses object lock
    public synchronized void carEntry(Car car) {
        System.out.println(gateName + " processing ENTRY for " + car.getCarId());
        carsEntered++;
        MallParking.carEnteredMall(car);  // class-level operation
    }

    // Exit booth operation — uses object lock
    public synchronized void carExit(Car car) {
        System.out.println(gateName + " processing EXIT for " + car.getCarId());
        carsExited++;
        MallParking.carExitedMall(car);  // class-level operation
    }
    
    public synchronized void printGateStats() {
        System.out.println("📊 " + gateName + " Stats → Entered: " + carsEntered + ", Exited: " + carsExited);
    }
}

class GateWorker extends Thread {
    private final Gate gate;
    private final boolean isEntry;
    private final Car car;

    public GateWorker(Gate gate, boolean isEntry, Car car) {
        this.gate = gate;
        this.isEntry = isEntry;
        this.car = car;
    }

    @Override
    public void run() {
        if (isEntry) {
            gate.carEntry(car);
        } else {
            gate.carExit(car);
        }
    }
}