/**
 * Chapter 10: Multithreading and Concurrency - Advance Locking Mechanism
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Instrument PoJo
 */
package com.learning.java.chapter10.AdvanceLockingMechanism;

import java.util.concurrent.atomic.AtomicInteger;

public class Instrument {
    private static final AtomicInteger counter = new AtomicInteger(1); // unique ID generator

	private final int instID; // auto-generated unique ID
    private final String name;
    private final double faceValue;
    private final double couponRate; // annual coupon rate
    private final int couponFrequency; // number of payments per year

    public Instrument(String name, double faceValue, double couponRate, int couponFrequency) {
        this.instID = counter.getAndIncrement(); // auto-generate unique ID
        this.name = name;
        this.faceValue = faceValue;
        this.couponRate = couponRate;
        this.couponFrequency = couponFrequency;
    }
    public int getInstID() { return instID; }
    public String getName() { return name; }
    public double getFaceValue() { return faceValue; }
    public double getCouponRate() { return couponRate; }
    public int getCouponFrequency() { return couponFrequency; }
}
