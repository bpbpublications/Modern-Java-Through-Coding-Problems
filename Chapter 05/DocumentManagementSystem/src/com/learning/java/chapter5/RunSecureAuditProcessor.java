/**
 * Chapter 5: Handling Files, Data, and Date-Time 
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Secure Audit Processor
 */
package com.learning.java.chapter5;

import java.nio.file.Path;
import java.nio.file.Paths;

public class RunSecureAuditProcessor {
    public static void main(String[] args) {
        SecureAuditProcessor processor = new SecureAuditProcessor();

        Path logFile = Paths.get("audit.log");
        processor.processLargeAuditLog(logFile);

        Path binaryFile = Paths.get("mapped_output.bin");
        processor.memoryMapWrite(binaryFile, "User login successful at 10:45 AM");

        Path realFile = Paths.get("transactions.txt");
        Path linkPath = Paths.get("latest-transactions-link.txt");
        processor.createSymbolicLink(realFile, linkPath);

        processor.safelyWriteToTempFile("TEMP AUDIT: Backup log line");

        processor.lockAndProcessFile(logFile);
    }
}

