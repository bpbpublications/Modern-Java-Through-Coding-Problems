package com.learning.java.chapter2;

public class SeniorCitizenAccount extends SavingsAccount {

	public SeniorCitizenAccount(String accountNumber, 
								String accountHolder, 
								double balance) 
	{
		super(accountNumber, accountHolder, balance, 7.5); // fixed higher interest rate for seniors
	}

	public void showSeniorBenefits() {
		System.out.println("This is a Senior Citizen Savings Account "
							+ "with higher interest and exclusive benefits.");
	}
}

