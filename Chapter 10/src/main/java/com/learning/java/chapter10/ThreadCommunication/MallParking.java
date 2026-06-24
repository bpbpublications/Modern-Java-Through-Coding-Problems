/**
 * Chapter 10: Multithreading and Concurrency - Thread Communication
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * MallParking
 */
package com.learning.java.chapter10.ThreadCommunication;

public class MallParking {
    private static int totalCarsInside = 0; // shared across all gates

    // Increment total cars inside the mall
    public static synchronized void carEnteredMall(Car car) {
        totalCarsInside++;
        System.out.println("🚗 " + car.getCarId() + " ENTERED the mall. [Total Inside: " + totalCarsInside + "]");
    }

    // Decrement total cars inside the mall
    public static synchronized void carExitedMall(Car car) {
        if (totalCarsInside > 0) {
            totalCarsInside--;
            System.out.println("🚙 " + car.getCarId() + " EXITED the mall. [Total Inside: " + totalCarsInside + "]");
        } else {
            System.out.println("⚠️  Error: Mall count mismatch for " + car.getCarId());
        }
    }
    
    public static synchronized int getTotalCarsInside() {
        return totalCarsInside;
    }
}
