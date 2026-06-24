/**
 * Chapter 3: Exception Handling Examples - Billing Management System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Reliable Invoice Writer with Guaranteed Clean-up
 */
package com.learning.java.chapter3;

import java.io.FileWriter;
import java.io.IOException;

public class InvoiceGenerator {
    public static void main(String[] args) {
        FileWriter writer = null;

        try
        {
            writer = new FileWriter("invoice.txt");
            writer.write("Invoice ID: 1001\n");
            writer.write("Customer: Gaurav Agarwal\n");
            writer.write("Total Amount: ₹4500\n");
            System.out.println("Invoice written successfully.");
        } 
        catch (IOException e) 
        {
            System.out.println("Error writing invoice: " + e.getMessage());
        } 
        finally 
        {
            try 
            {
                if (writer != null) 
                {
                    writer.close();
                    System.out.println("Invoice file closed.");
                }
            } 
            catch (IOException e) 
            {
                System.out.println("Error closing file: " + e.getMessage());
            }
            System.out.println("Invoice processing finished.");
        }
    }
}
