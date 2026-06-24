package com.learning.java.chapter5.xml;

import java.io.File;
import java.util.List;

import com.learning.java.chapter5.model.BankTransaction;

public class RunXMLBankingReport {
    public static void main(String[] args) {
        try 
        {
            File xmlFile = new File("banking-report.xml");
            if (!xmlFile.exists()) {
                System.out.println("File not found.");
                return;
            }

            RegulatoryXmlReportProcessor processor = new RegulatoryXmlReportProcessor();
            processor.loadDocument(xmlFile.getPath());
            System.out.println("All Transactions:");
            List<BankTransaction> transactions = processor.getAllTransactions();
            processor.printTransactionSummary(transactions);
            
            System.out.println("\nTotal Debit: " + processor.calculateTotalAmountByType("debit"));
            System.out.println("Total Credit: " + processor.calculateTotalAmountByType("credit"));

            System.out.println("\nOnly Debit Transactions:");
            List<BankTransaction> debits = processor.getTransactionsByType("debit");
            debits.forEach(System.out::println);
        } 
        catch (Exception e) {
            System.out.println("Error parsing XML: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
