package com.learning.java.chapter2;

public class UPIPayment implements Payment {
    private String upiId;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }
    
	@Override
    public void pay(double amount) {P
        System.out.println("Paid ₹" + amount + " using UPI: " + upiId);
    }
}
