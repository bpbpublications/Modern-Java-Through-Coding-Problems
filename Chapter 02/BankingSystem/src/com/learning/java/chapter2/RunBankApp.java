package com.learning.java.chapter2;

public class RunBankApp {
    public static void main(String[] args) {
    	// Deposit 40,000 into account
        Account account = new Account("123456", "Gaurav Agarwal", 40000);
        account.deposit(1000);
        account.withdraw(1200);
        System.out.println(account.getStatement());
    }
}


