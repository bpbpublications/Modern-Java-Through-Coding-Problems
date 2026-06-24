package com.learning.java.chapter5;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import java.util.stream.Collectors;

public class FinancialReconciliationProcessor {

    private final Path transactionFile;
    private final Path reconciliationDir;

    public FinancialReconciliationProcessor(Path transactionFile, Path reconciliationDir) {
        this.transactionFile = transactionFile;
        this.reconciliationDir = reconciliationDir;
    }

    public void processFailedTransactions() throws IOException 
    {
        if (!Files.exists(transactionFile)) {
            System.err.println("Transaction file not found: " + transactionFile);
            return;
        }

        List<String> failedTransactions;

        try (BufferedReader reader = Files.newBufferedReader(transactionFile, StandardCharsets.UTF_8)) {
            failedTransactions = reader.lines()
                    .filter(line -> line.contains("FAILED"))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            System.err.println("Error reading transaction file: " + e.getMessage());
            return;
        }

        if (failedTransactions.isEmpty()) {
            System.out.println("No failed transactions found.");
            return;
        }

        try {
            // Create reconciliation directory if it doesn't exist
            if (!Files.exists(reconciliationDir)) {
                Files.createDirectories(reconciliationDir);
            }

            // Use temp file for safe intermediate output
            Path tempReport = Files.createTempFile(reconciliationDir, "recon_", ".tmp");

            FileLock lock = null; // separate so we can release manually
            
            // Open FileChannel with create, write, and truncate existing options
            try (FileChannel channel = FileChannel.open(tempReport, 
            		StandardOpenOption.CREATE, 
            		StandardOpenOption.WRITE, 
            		StandardOpenOption.TRUNCATE_EXISTING);
            		)
            {
            	lock = channel.tryLock(); // try locking AFTER channel is open
                if (lock != null) 
                {
                	// Write using BufferedWriter wrapping the locked FileChannel
                	try (BufferedWriter writer = new BufferedWriter(Channels.newWriter(channel, "UTF-8"))) 
                	{
                		for (String record : failedTransactions)
                        {
                            writer.write(record);
                            writer.newLine();
                        }
                        // Flush explicitly to ensure all data is written before releasing resources
                        writer.flush();
                    }
                    System.out.println("Reconciliation report written: " + tempReport);
                } 
                else 
                {
                    System.err.println("File locking failed: Could not acquire exclusive lock on temp " + tempReport);
                }
            } 
            catch (IOException e) 
            {
                System.err.println("Error writing reconciliation report: " + e.getMessage());
                e.printStackTrace(); 
                throw e;
            }
            finally
            {
            	if (lock != null && lock.isValid()) {
            		try {
                        lock.release(); // manually release lock before channel closes
                    } catch (IOException e) {
                        System.err.println("Error releasing file lock: " + e.getMessage());
                    }
            	}
            }
            
            // Move temp file to final report with timestamped name
            String timestamp = String.valueOf(System.currentTimeMillis());
            Path finalReport = reconciliationDir.resolve("reconciliation_" + timestamp + ".log");
            Files.move(tempReport, finalReport, StandardCopyOption.REPLACE_EXISTING);

            // Create or update symbolic link to latest report (optional)
            Path symlink = reconciliationDir.resolve("latest_reconciliation.log");
            try 
            {
                if (Files.exists(symlink)) 
                {
                    Files.delete(symlink);
                }
                Files.createSymbolicLink(symlink, finalReport.getFileName());
            } 
            catch (UnsupportedOperationException | IOException e) {
                System.err.println("Could not create symbolic link: " + e.getMessage());
                e.printStackTrace(); 
                throw e;
            }

            System.out.println("**** Reconciliation Completed ****");
            System.out.println("Failed transactions logged to: " + finalReport);

        } 
        catch (IOException e) 
        {
            System.err.println("Error writing reconciliation report: " + e.getMessage());
            throw e;
        }
    }
    
    public void listFiles() throws IOException 
    {
        Path folder = reconciliationDir;

        if (!Files.exists(folder)) {
            System.err.println("Directory does not exist: " + folder.toAbsolutePath());
            return;
        }
        
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(folder)) 
        {
            for (Path file : stream) 
            {
                BasicFileAttributes attrs = Files.readAttributes(file, BasicFileAttributes.class, LinkOption.NOFOLLOW_LINKS);

                if (attrs.isSymbolicLink()) {
                    Path target;
                    try {
                        target = Files.readSymbolicLink(file);
                        System.out.println("[SYMLINK] " + file.getFileName() + " -> " + target);
                    } catch (IOException e) {
                        System.out.println("[SYMLINK] " + file.getFileName() + " -> [Invalid or broken link]");
                    }
                } else if (attrs.isRegularFile()) {
                    System.out.println("[FILE]    " + file.getFileName());
                } else if (attrs.isDirectory()) {
                    System.out.println("[DIR]     " + file.getFileName());
                } else {
                    System.out.println("[OTHER]   " + file.getFileName());
                }
            }
        } 
        catch (IOException e) {
            System.err.println("Error listing files: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }
}
