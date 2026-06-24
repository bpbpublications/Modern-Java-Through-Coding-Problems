/**
 * Chapter 3: Exception Handling Examples - Loan Application
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Loan application class to hold details related to Loan
 */
package com.learning.java.chapter3;

public class LoanApplication {
	private String name;
	private double amount;
	private int    tenureMonths;
	private double annualRate;

    public LoanApplication(String name, 
    		 		       double amount, 
    		 		       int tenureMonths, 
    		 		       double annualRate) 
    {
        this.name = name;
        this.amount = amount;
        this.tenureMonths = tenureMonths;
        this.annualRate = annualRate;
    }
    
    // Add getter methods
    public String getName() { return name; }
    public double getAmount() { return amount; }
    public int getTenureMonths() { return tenureMonths; }
    public double getAnnualRate() { return annualRate; }
}

