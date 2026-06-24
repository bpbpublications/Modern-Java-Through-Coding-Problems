package com.learning.java.chapter3;

public class LoanDashboardV2 {
    public static void main(String[] args) {
        double emiInINR = 16000;
        System.out.println("EMI (INR): ₹" + emiInINR);

        CurrencyConverterV2 rateService = new CurrencyConverterV2();
        double usdRate = rateService.fetchInrToUsdRate().orElse(0.0);
        double emiInUSD = emiInINR * usdRate;
        System.out.printf("EMI (USD): $%.2f\n", emiInUSD);
    }
}
