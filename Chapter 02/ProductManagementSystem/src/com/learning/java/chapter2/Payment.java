package com.learning.java.chapter2;

abstract class Payment {
    private double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    // Abstract method
    public abstract void processPayment();
}
