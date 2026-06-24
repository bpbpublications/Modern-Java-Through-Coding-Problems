/**
 * Chapter 5: Handling Files, Data, and Date-Time 
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Secure Doc Portal
 */
package com.learning.java.chapter5;

import java.io.IOException;

public class RunSecureDocPortal {

    public static void main(String[] args) {
        try {
            SecureDocumentPortal portal = new SecureDocumentPortal("documents");

            // Save a text document - salary report
            String reportContent = """
                    Employee Salary Report - July 2025
                    -----------------------------------
                    Name: Rahul Gupta
                    Department: Finance
                    Monthly Salary: ₹94,000
                    Bank: ICICI Bank
                    Account Number: XXXX-XXXX-1234
                    """;
            portal.saveTextDocument("report.pdf", reportContent);

            // Save a binary document - confidential file
            byte[] binaryData = ("Account No: 9876543210\nIFSC: HDFC0001234\nPAN: ABCDE1234F").getBytes();
            portal.saveBinaryDocument("confidential.dat", binaryData);

            // Read and print the text document
            String content = portal.readTextDocument("report.pdf");
            System.out.println("\n=== Content of report.pdf ===");
            System.out.println(content);

            // Read binary data
            byte[] readBytes = portal.readBinaryDocument("confidential.dat");
            System.out.println("\n=== Content of confidential.dat ===");
            System.out.println(new String(readBytes));

            // Check if a file exists
            System.out.println("\nDoes 'report.pdf' exist? " + portal.documentExists("report.pdf"));

            // Print file metadata
            portal.printMetadata("report.pdf");

            // Show normalized path
            System.out.println("\nNormalized Path: " + portal.getNormalizedPath("../documents/report.pdf"));

        } catch (IOException e) {
            System.err.println("Error occurred: " + e.getMessage());
        }
    }
}
