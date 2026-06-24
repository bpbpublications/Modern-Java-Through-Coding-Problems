package com.learning.java.chapter5;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class ReconciliationEngine {

    public List<Transaction> loadTransactions(String filePath) throws IOException 
    {
        List<Transaction> transactions = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(Paths.get(filePath))) 
        {
            String line;

            while ((line = reader.readLine()) != null) 
            {
                String[] parts = line.split(",");

                if (parts.length == 4) 
                {
                    Transaction txn = new Transaction(
                            parts[0].trim(),						 // transactionId
                            parts[1].trim(),						// accountNumber
                            Double.parseDouble(parts[2].trim()),   // amount
                            parts[3].trim()						  // status
                    );
                    transactions.add(txn);
                }
            }
        }
        catch (NoSuchFileException e) 
        {
        	throw new IOException("The file '" + filePath + "' was not found.", e);
        } 
        catch (IOException e) 
        {
        	throw new IOException("Error while reading the transaction file: " + filePath, e);
        }

        return transactions;
    }

    public void reconcileTransactions(List<Transaction> transactions, String outputPath) throws IOException {
        List<Transaction> flagged = new ArrayList<>();

        for (Transaction txn : transactions) {
            if ("FAILED".equalsIgnoreCase(txn.getStatus()) || txn.getAmount() < 0) {
                flagged.add(txn);
            }
        }

        // Writing flagged records to a reconciliation report
        Path output = Paths.get(outputPath);
        
        FileLock lock = null; // separate so we can release manually

        // Lock the file for safe concurrent writing
        // Open FileChannel with create, write, and truncate existing options
        try (FileChannel channel = FileChannel.open(output, 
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
                    for (Transaction t : flagged) 
                    {
                        writer.write(t.toString());
                        writer.newLine();
                    }
                    // Flush explicitly to ensure all data is written before releasing resources
                    writer.flush();
                }
                System.out.println("Reconciliation report written: " + outputPath);
            } 
            else 
            {
                System.err.println("File locking failed: Could not acquire exclusive lock on " + outputPath);
            }

        } 
        catch (IOException e) {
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
        
    }
}
