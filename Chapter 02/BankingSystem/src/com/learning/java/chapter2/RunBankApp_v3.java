package com.learning.java.chapter2;

public class RunBankApp_v3 {

    public static void main(String[] args) {
        Account acc1 = new SavingsAccount("SAV101", "Gaurav", 20000, 4.4); // Upcasting
        acc1.deposit(1000);
        acc1.getBalance();// Dynamic method dispatch
    }
}
