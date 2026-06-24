/**
 * Chapter 10: Multithreading and Concurrency - Thread Communication
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Car PoJo
 */
package com.learning.java.chapter10.ThreadCommunication;

public class Car {
    private final String carId;
    public Car(String carId) { this.carId = carId; }
    public String getCarId() { return carId; }
}