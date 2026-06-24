package com.learning.java.chapter2;

public class SavingsAccount extends Account {
    protected double interestRate;

	public SavingsAccount(String accountNumber, 
					      String accountHolder, 
					      double balance, 
					      double interestRate) 
	{
		super(accountNumber, accountHolder, balance);
		this.interestRate = interestRate;
	}

	public void addInterest() {
		double interest = getBalance() * interestRate / 100;
		deposit(interest);
		System.out.println("Interest of ₹" + interest + " added at rate " + interestRate + "%.");
	}
	
	@Override
	public double getBalance() {
		System.out.println("Balance of Savings Account is: " + super.getBalance());
		return super.getBalance();
	}	
}

