package com.learning.java.chapter8.TaskScheduling;

import java.util.Random;

class FXCurrencyRateCache {
    private volatile double usdToInr;
    private volatile double eurToInr;
    private final Random random = new Random();

    // Simulate refreshing currency rates in safe, visible updates
    public void refreshRates() {
        usdToInr = 80 + random.nextDouble() * 5; // Simulated range: 80–85
        eurToInr = 90 + random.nextDouble() * 5; // Simulated range: 90–95
        System.out.printf("[%s] Cache refreshed: USD→INR=%.2f, EUR→INR=%.2f%n",
                Thread.currentThread().getName(), usdToInr, eurToInr);
    }

    public double getUsdToInr() {
        return usdToInr;
    }

    public double getEurToInr() {
        return eurToInr;
    }
}
