/**
 * Chapter 3: Exception Handling Examples - Secure Loan Application
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Loan application
 */
package com.learning.java.chapter3;

public class RunLoanApp {
    public static void main(String[] args) {
        LoanApplication app1 = new LoanApplication("Rohit Sharma", 0);  // Invalid
        LoanApplication app2 = new LoanApplication("Priya Verma", 500000); // Valid

        LoanProcessor processor = new LoanProcessor();
        processor.process(app1);
        processor.process(app2);
    }
}
