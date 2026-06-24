package com.learning.java.chapter2;

public class CardPayment extends Payment {
    public CardPayment(double amount) {
        super(amount);
    }

    @Override
    public void processPayment() {
        System.out.println("Processing card payment of " + getAmount());
    }

}
