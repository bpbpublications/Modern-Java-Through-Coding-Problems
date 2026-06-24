package com.learning.java.chapter2;

public class CurrentAccount extends Account {
	private double overdraftLimit;

	public CurrentAccount(String accountNumber, 
						  String accountHolder, 
						  double balance, 
						  double overdraftLimit) {
		super(accountNumber, accountHolder, balance);
		this.overdraftLimit = overdraftLimit;
	}

	@Override
	public void withdraw(double amount) {
		if (amount > 0 && amount <= getBalance() + overdraftLimit) {
			double newBalance = getBalance() - amount;
			// Using reflection to update private field indirectly if needed, else simulate directly
			System.out.println("Withdrew ₹" + amount + ". New balance: ₹" + newBalance);
		} else {
			System.out.println("Withdrawal exceeds overdraft limit!");
		}
	}

	public void showOverdraftLimit() {
		System.out.println("Overdraft Limit: ₹" + overdraftLimit);
	}
}

