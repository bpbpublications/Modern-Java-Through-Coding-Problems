package com.learning.java.chapter5;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class RunFinancialReconciliation 
{
    public static void main(String[] args) 
    {
        Path inputFile = Paths.get("data", "transactions.csv");
        Path outputDir = Paths.get("output", "reconciliation");
        FinancialReconciliationProcessor processor = new FinancialReconciliationProcessor(inputFile, outputDir);
        try 
        {
			processor.processFailedTransactions();
			processor.listFiles();
        }
        catch (IOException e)
        {
            System.err.println("Reconciliation failed: " + e.getMessage());
        }
    }
}

