/**
 * Chapter 3: Exception Handling Examples - Billing Management System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Billing Item class to read from CSV file
 */
package com.learning.java.chapter3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class BillingItems {
    public static void main(String[] args) {
        double total = 0.0;
        Scanner fileScanner = null;

        try 
        {
            File file = new File("items.csv"); // Now reading CSV file
            fileScanner = new Scanner(file);
            // Skip header line
            if (fileScanner.hasNextLine()) {
                fileScanner.nextLine();
            }

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");  // Using comma as delimiter

                if (parts.length != 2) {
                    System.out.println("Invalid line format: " + line);
                    continue;
                }

                String itemName = parts[0].trim();
                if (itemName.isEmpty()) {
                    System.out.println("Warning: Empty item name in line: " + line);
                    continue;
                }
                
                double price = Double.parseDouble(parts[1].trim());
                if (price < 0) {
                    System.out.println("Warning: Negative price for item: " + itemName);
                    continue;
                }
                total += price;
                System.out.println("Item: " + itemName + " | Price: ₹" + price);
            }

            System.out.println("Total Bill: ₹" + total);
        } catch (FileNotFoundException e) {
            System.out.println("Error: Billing items.csv file not found.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid price format in file.");
        } finally {
            if (fileScanner != null) {
                fileScanner.close();
            }
            System.out.println("Billing process completed.");
        }
    }
}
