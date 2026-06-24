/**
 * Chapter 5: Handling Files, Data, and Date-Time 
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Secure Audit Processor
 */
package com.learning.java.chapter5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class SecureAuditProcessor {

    public void processLargeAuditLog(Path logFilePath) 
    {
        if (Files.notExists(logFilePath)) 
        {
            System.err.println("Log file not found: " + logFilePath);
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(logFilePath))
        {
            String line;
            while ((line = reader.readLine()) != null) 
            {
                if (line.contains("ERROR")) {
                    System.out.println("ALERT: " + line);
                }
            }
        } 
        catch (IOException e) 
        {
            System.err.println("Error reading audit log: " + e.getMessage());
        }
    }

    public void memoryMapWrite(Path filePath, String content)
    {
        try (RandomAccessFile raf = new RandomAccessFile(filePath.toFile(), "rw");
             FileChannel channel = raf.getChannel()) 
        {
            ByteBuffer buffer = ByteBuffer.wrap(content.getBytes());
            channel.map(FileChannel.MapMode.READ_WRITE, 0, content.length()).put(buffer);
        } 
        catch (IOException e) 
        {
            System.err.println("Memory-mapped write failed: " + e.getMessage());
        }
    }

    public void createSymbolicLink(Path target, Path link) 
    {
        try 
        {
            if (!Files.exists(link))
            {
                Files.createSymbolicLink(link, target);
                System.out.println("Symbolic link created: " + link + " -> " + target);
            }
        }
        catch (UnsupportedOperationException | IOException e) 
        {
            System.err.println("Failed to create symbolic link: " + e.getMessage());
        }
    }

    public void safelyWriteToTempFile(String data) 
    {
        try {
            Path tempFile = Files.createTempFile("audit-temp", ".log");
            Files.write(tempFile, data.getBytes());
            System.out.println("Written to temp file: " + tempFile.toAbsolutePath());
            Files.deleteIfExists(tempFile);
        } catch (IOException e) {
            System.err.println("Error with temp file: " + e.getMessage());
        }
    }

    public void lockAndProcessFile(Path filePath) 
    {
        try (RandomAccessFile raf = new RandomAccessFile(filePath.toFile(), "rw");
             FileChannel channel = raf.getChannel();
             FileLock lock = channel.lock()) 
        {
            System.out.println("File locked for safe processing: " + filePath);
            // Simulate secure processing
            List<String> lines = Files.readAllLines(filePath);
            lines.stream().filter(l -> l.contains("ACCESS")).forEach(System.out::println);

        } 
        catch (IOException e) {
            System.err.println("File locking failed: " + e.getMessage());
        }
    }
}
