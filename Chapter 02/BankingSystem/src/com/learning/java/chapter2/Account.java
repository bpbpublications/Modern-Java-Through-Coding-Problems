package com.learning.java.chapter2;

public class Account {
	private String accountNumber;
	private String accountHolder;
	private double balance;

	public Account(String accountNumber, String accountHolder, double balance) {
		this.accountNumber = accountNumber;
		this.accountHolder = accountHolder;
		this.balance = balance;
	}

	public void deposit(double amount) {
		if (amount > 0) {
			balance += amount;
			System.out.println("Deposited ₹" + amount + ". New balance: ₹" + balance);
		} else {
			System.out.println("Invalid deposit amount!");
		}
	}

	public void withdraw(double amount) {
		if (amount > 0 && amount <= balance) {
			balance -= amount;
			System.out.println("Withdrew ₹" + amount + ". New balance: ₹" + balance);
		} else {
			System.out.println("Invalid or insufficient funds!");
		}
	}

	public double getBalance() {
		return balance;
	}

	public String getStatement() {
		return String.format("""
				-------------------------------
				    Account Summary
				-------------------------------	
				Account Number : %s
				Account Holder : %s
				Balance        : ₹%.2f
				""", accountNumber, accountHolder, balance);
	}
}


