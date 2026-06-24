package com.learning.java.chapter5;

public class Transaction {
    private String transactionId;
    private String accountNumber;
    private double amount;
    private String status;

    public Transaction(String transactionId, String accountNumber, double amount, String status) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.status = status;
    }

    // Getters
    public String getTransactionId() {
        return transactionId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString() {
        return transactionId + "," + accountNumber + "," + amount + "," + status;
    }
}

