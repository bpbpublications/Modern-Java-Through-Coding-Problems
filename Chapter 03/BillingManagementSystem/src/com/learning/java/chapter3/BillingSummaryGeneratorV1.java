/**
 * Chapter 3: Exception Handling Examples - Billing Management System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Billing Summary Report Generator - V1
 */
package com.learning.java.chapter3;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class BillingSummaryGeneratorV1 {
    public static void main(String[] args) {
        File inputFile = new File("items_v2.csv");
        File outputFile = new File("summary.txt");

        Scanner scanner = null;
        FileWriter writer = null;

        try {
            scanner = new Scanner(inputFile);
            writer = new FileWriter(outputFile);

            double grandTotal = 0.0;
            int lineNumber = 0;
            int skippedLines = 0;

            // Skip header
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            while (scanner.hasNextLine()) {
                lineNumber++;
                String line = scanner.nextLine();
                String[] parts = line.split(",");

                if (parts.length != 3) {
                    System.out.println("Skipping invalid line: " + line);
                    skippedLines++;
                    continue;
                }

                try {
                    String item = parts[0].trim();
                    int quantity = Integer.parseInt(parts[1].trim());
                    double price = Double.parseDouble(parts[2].trim());

                    // Simulate business logic error
                    if (price == 0) {
                        throw new ArithmeticException("Price cannot be zero for item: " + item);
                    }

                    double total = quantity * price;
                    grandTotal += total;

                    writer.write(item + " - Qty: " + quantity + ", Price: ₹" + price + ", Total: ₹" + total + "\n");

                } catch (NumberFormatException e) {
                    System.out.println("Line " + lineNumber + " has invalid number format: " + line);
                    skippedLines++;
                }
            }

            writer.write("Grand Total: ₹" + grandTotal + "\n");
            System.out.println("Summary file written successfully.");

        } catch (IOException | ArithmeticException e) {
            System.out.println("Error: " + e.getClass().getSimpleName() + " - " + e.getMessage());
        } finally {
            if (scanner != null) {
                scanner.close();
            }
            try {
                if (writer != null) {
                    writer.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing writer: " + e.getMessage());
            }
            System.out.println("Billing process completed.");
        }
    }
}
