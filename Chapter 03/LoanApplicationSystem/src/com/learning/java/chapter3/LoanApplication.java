/**
 * Chapter 3: Exception Handling Examples - Secure Loan Application
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Loan application class to hold details related to Loan
 */
package com.learning.java.chapter3;

import java.util.UUID;

class LoanApplication {
    private final String appId;
    private final String applicantName;
    private final double loanAmount;

    public LoanApplication(String applicantName, double loanAmount) {
        this.appId = UUID.randomUUID().toString(); // Correlation ID
        this.applicantName = applicantName;
        this.loanAmount = loanAmount;
    }

    public String getAppId() {
        return appId;
    }

    public String getMaskedName() {
        return applicantName.charAt(0) + "****";
    }

    public double getLoanAmount() {
        return loanAmount;
    }
}
