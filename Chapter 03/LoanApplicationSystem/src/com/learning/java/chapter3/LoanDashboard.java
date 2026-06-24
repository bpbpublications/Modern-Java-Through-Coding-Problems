/**
 * Chapter 3: Exception Handling Examples - Currency Converter
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * LoanDashboard using currency converter
 */
package com.learning.java.chapter3;

import java.util.Optional;

public class LoanDashboard {
    public static void main(String[] args) {
        double emiInINR = 12000;
        System.out.println("EMI (INR): ₹" + emiInINR);

        CurrencyConverter converter = new CurrencyConverter();
        Optional<Double> usdRateOpt = converter.fetchInrToUsdRate();

        if (usdRateOpt.isPresent()) {
            double usdRate = usdRateOpt.get();
            double emiInUSD = emiInINR * usdRate;
            System.out.printf("EMI (USD): $%.2f\n", emiInUSD);
        } else {
            System.out.println("USD conversion unavailable. Displaying INR only.");
        }
    }
}
