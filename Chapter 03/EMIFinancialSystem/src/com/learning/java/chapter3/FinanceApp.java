/**
 * Chapter 3: Exception Handling Examples - Finance EMI app input handler
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * A finance loan application calculates EMI from user input.
 */
package com.learning.java.chapter3;

import java.util.Scanner;

public class FinanceApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double loanAmount 			= 0;
        int durationMonths 			= 12;    // Loan tenure in months
        double annualInterestRate 	= 10;   // Annual interest rate in %
        System.out.println("**** EMI Calculator **** ");
        while (true) 
        {
            try 
            {
                System.out.print("Enter Loan Amount : ");
                String input = scanner.nextLine();
                loanAmount = Double.parseDouble(input);
                if (loanAmount <= 0) {
                    System.out.println("Please enter a positive amount.");
                    continue;
                }
                break;
            } 
            catch (NumberFormatException e) 
            {
                System.out.println("Invalid input. Please enter a numeric value (e.g., 400).");
            }
        }
        
        double emi = calculateEMI(loanAmount, durationMonths, annualInterestRate);
        double totalAmount = emi * durationMonths;
        double totalInterest = totalAmount - loanAmount;
        
        System.out.println("Calculated EMI     : " + String.format("%.2f", emi));
        System.out.println("Total Amount to Pay: " + String.format("%.2f", totalAmount));
        System.out.println("Total Interest     : " + String.format("%.2f", totalInterest));
        scanner.close();
    }

    public static double calculateEMI(double principal, int months, double annualRate) 
    {
        double monthlyRate = annualRate / 12 / 100;
        return (principal * monthlyRate * Math.pow(1 + monthlyRate, months)) /
               (Math.pow(1 + monthlyRate, months) - 1);
    }
}
