package com.learning.java.chapter8.AdvanceAutomation;

import java.io.File;

public class LogFileCompressionApp {

	private static final String LOGS_DIR = "C:/data/prod/ftp/logs";
    private static final String LOG_FILE = LOGS_DIR + "/system.log";

    public static void main(String[] args) throws Exception {
    	 System.out.println("Automated Log Compression Started.");
    	// Step 1: Ensure directory exists
        File dir = new File(LOGS_DIR);
        if (!dir.exists()) {
            boolean created = dir.mkdirs();
            System.out.println("Created directory: " + dir.getAbsolutePath() + " = " + created);
        }
        
        // Step 2: Simulate log generation
        CompressionUtils.simulateLogEntries(LOG_FILE);

        // Step 3: Compress log file in multiple formats
        String zipFile = LOGS_DIR + "/system_logs.zip";
        String gzipFile = LOGS_DIR + "/system_logs.gz";
        String deflateFile = LOGS_DIR + "/system_logs.deflate";
        // Step 4: Apply different Compression techniques
        CompressionUtils.zipFile(LOG_FILE, zipFile);
        CompressionUtils.gzipFile(LOG_FILE, gzipFile);
        CompressionUtils.deflateToFile(LOG_FILE, deflateFile);

        // Step 5: Print Comparison summary
        printCompressionSummary(LOG_FILE, zipFile, gzipFile, deflateFile);

        System.out.println("Automated Log Compression Completed.");
    }

    // Console compression comparison
    private static void printCompressionSummary(String logFile, String zipFile, String gzipFile, String deflatedFile) {
        File original = new File(logFile);
        File zip = new File(zipFile);
        File gzip = new File(gzipFile);
        File deflated = new File(deflatedFile);
        System.out.println("\n Log File Compression Summary:");
        System.out.println("---------------------------------------------");
        System.out.printf("%-15s %-15s %-10s%n", "Method", "Output Size (bytes)", "Ratio");
        System.out.println("---------------------------------------------");
        System.out.printf("%-15s %-15d %-10.2f%n", "Original", original.length(), 1.0);
        System.out.printf("%-15s %-15d %-10.2f%n", "ZIP", zip.length(), (double) zip.length() / original.length());
        System.out.printf("%-15s %-15d %-10.2f%n", "GZIP", gzip.length(), (double) gzip.length() / original.length());
        System.out.printf("%-15s %-15d %-10.2f%n", "Deflater", deflated.length(), (double) deflated.length() / original.length());
        System.out.println("---------------------------------------------");
    }
}
