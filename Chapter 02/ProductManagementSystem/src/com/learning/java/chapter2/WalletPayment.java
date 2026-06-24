package com.learning.java.chapter2;

public class WalletPayment extends Payment implements Refundable {
    public WalletPayment(double amount) {
        super(amount);
    }

    @Override
    public void processPayment() {
        System.out.println("Processing wallet payment of $" + getAmount());
    }

    @Override
    public void initiateRefund() {
        System.out.println("Refund initiated for wallet payment of $" + getAmount());
    }
}
