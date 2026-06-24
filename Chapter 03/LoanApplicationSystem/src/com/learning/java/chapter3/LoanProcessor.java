/**
 * Chapter 3: Exception Handling Examples - Secure Loan Application
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Loan Processor 
 */
package com.learning.java.chapter3;

class LoanProcessor {
    public void process(LoanApplication application) {
    	AppLoggerJUL.info(application.getAppId(), "Processing loan application for " + application.getMaskedName());

        try {
            if (application.getLoanAmount() <= 0) {
                throw new IllegalArgumentException("Loan amount must be positive");
            }

            // Simulate processing steps
            Thread.sleep(100); // Simulated delay
            AppLoggerJUL.info(application.getAppId(), "Loan approved for amount: ₹" + application.getLoanAmount());

        } catch (Exception e) {
        	AppLoggerJUL.error(application.getAppId(), "Loan processing failed", e);
        }
    }
}

