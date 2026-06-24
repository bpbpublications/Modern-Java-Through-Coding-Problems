/**
 * Chapter 10: Multithreading and Concurrency - Advance Locking Mechanism
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * AccruedInterestTask
 */
package com.learning.java.chapter10.AdvanceLockingMechanism;

import java.util.concurrent.Callable;

public class AccruedInterestTask implements Callable<String>{
    private final Instrument instrument;

    public AccruedInterestTask(Instrument instrument) { this.instrument = instrument; }

    @Override
    public String call() throws Exception 
    {
        // Simple dummy accrued interest calculation
        double accruedInterest = instrument.getFaceValue() * instrument.getCouponRate() / instrument.getCouponFrequency();
        Thread.sleep(4000); // simulate computation delay
        return Thread.currentThread().getName() + " processed " +
        instrument.getName() + " [instID: " + instrument.getInstID() + "]" +
        " => Accrued Interest: " + String.format("%.2f", accruedInterest);
    }
}
