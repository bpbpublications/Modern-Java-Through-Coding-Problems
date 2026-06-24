package com.learning.java.chapter2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RunBankApp_v2 {
	public static void main(String[] args) {
		printTitle("Welcome to Java Bank Application");
		
		// 1. Regular Savings Account
        SavingsAccount gaurav = new SavingsAccount("SAV001", "Gaurav Agarwal", 10000, 4.5);
        System.out.println("[Savings Account] Created for John");
        System.out.println(gaurav.getStatement());
        gaurav.deposit(2000);
        gaurav.addInterest();
        gaurav.withdraw(1500);
        System.out.println(gaurav.getStatement());
		
		// 2. Current Account
        CurrentAccount rahul = new CurrentAccount("CUR001", "Rahul Gupta", 5000, 2000);
        System.out.println("[Current Account] Created for Amit");
        System.out.println(rahul.getStatement());
        rahul.showOverdraftLimit();
        rahul.withdraw(6000); // within overdraft
        rahul.withdraw(2000); // exceeds overdraft
        System.out.println(rahul.getStatement());		
		
        // 3. Senior Citizen Savings Account
        SeniorCitizenAccount parmod = new SeniorCitizenAccount("SAV002", "Pramod Agarwal", 15000);
        System.out.println("[Senior Citizen Account] Created for Ria");
        System.out.println(parmod.getStatement());
        parmod.addInterest();
        parmod.withdraw(3000);
        parmod.showSeniorBenefits();
        System.out.println(parmod.getStatement());

        printTitle("Thank you for banking with us!");
	}
	
	private static void printTitle(String msg) {
		System.out.println("==================================");
		System.out.println(" " + msg);
		System.out.println("==================================\n");
	}

	private static void printSeparator() {
		System.out.println("\n----------------------------------\n");
	}

	private static String getDateTime() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm:ss a");
		return LocalDateTime.now().format(formatter);
	}
}


