/**
 * Chapter 3: Exception Handling Examples - Loan Application
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Process multiple loan applications & generate Loan Report
 */
package com.learning.java.chapter3;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class LoanReportGenerator {
    public static void main(String[] args) {
        LoanApplication[] applications = {
            new LoanApplication("Gaurav Agarwal", 50000, 12, 10),
            new LoanApplication("Rahul Jain", -10000, 12, 10),  // Invalid amount
            new LoanApplication(null, 60000, 12, 10),          // Missing name
            new LoanApplication("Pramod Chand", 40000, 0, 10), // Invalid tenure
        };

        for (LoanApplication app : applications) 
        {
            try 
            {
                processApplication(app);
            } catch (IOException e) {
                System.out.println("Checked Exception: Unable to write report for " + app.getName());
            } catch (RuntimeException e) {
                System.out.println("Unchecked Exception: " + e.getMessage());
            }
        }

        // Simulated system-level error (for illustration only)
        try {
            throw new StackOverflowError("Simulated system-level error");
        } catch (Error err) {
            System.out.println("Caught an Error: " + err);
        }
    }

    public static void processApplication(LoanApplication app) throws IOException 
    {
    	validate(app);

        double emi = FinanceApp.calculateEMI(app.getAmount(), app.getTenureMonths(), app.getAnnualRate());
        writeReport(app.getName(), app.getAmount(), app.getTenureMonths(), app.getAnnualRate(), emi);
        System.out.println("Report successfully written for " + app.getName());
    }
    
    private static void validate(LoanApplication app) {
        if (app.getName() == null) {
            throw new NullPointerException("Applicant name is missing");
        }
        if (app.getAmount() <= 0) {
            throw new IllegalArgumentException("Loan amount must be positive");
        }
        if (app.getTenureMonths() <= 0) {
            throw new IllegalArgumentException("Tenure must be > than zero");
        }
    }    

    public static void writeReport(String name, double amount, int months, double rate, double emi) throws IOException {
        File file = new File(name + "_LoanReport.txt");
        try (FileWriter writer = new FileWriter(file)) {
	        writer.write("Loan Report for " + name + "\n");
	        writer.write("Amount: " + amount + "\n");
	        writer.write("Tenure: " + months + " months\n");
	        writer.write("Annual Rate: " + rate + "%\n");
	        writer.write("Calculated EMI: " + emi + "\n");
        }
    }
}

