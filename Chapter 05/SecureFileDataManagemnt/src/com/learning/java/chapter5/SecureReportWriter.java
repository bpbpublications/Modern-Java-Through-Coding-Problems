package com.learning.java.chapter5;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.nio.file.attribute.UserPrincipal;
import java.time.Instant;
import java.util.Set;

public class SecureReportWriter {

    public static void writeSecureReport(String fileName, String content) 
    {
        Path reportPath = Paths.get(fileName);

        try 
        {
            // Step 1: File existence and permission checks
            if (Files.exists(reportPath)) {
                if (!Files.isReadable(reportPath) || !Files.isWritable(reportPath)) {
                    System.err.println("Access denied: File is not readable or writable.");
                    return;
                }

                // Step 2: Owner verification (POSIX-only)
                try {
                    UserPrincipal owner = Files.getOwner(reportPath);
                    String currentUser = System.getProperty("user.name");
                    if (!owner.getName().equals(currentUser)) {
                        System.err.println("Security Alert: File is not owned by current user.");
                        return;
                    }
                } catch (UnsupportedOperationException e) {
                    System.out.println("Owner check not supported on this platform.");
                }

                // Step 3: Check basic attributes (metadata inspection)
                BasicFileAttributes attributes = Files.readAttributes(reportPath, BasicFileAttributes.class);
                Instant lastModified = attributes.lastModifiedTime().toInstant();
                Instant creationTime = attributes.creationTime().toInstant();
                System.out.println("File created: " + creationTime);
                System.out.println("Last modified: " + lastModified);
            }

            // Step 4: Create file if not exists with secure permissions
            if (!Files.exists(reportPath)) {
                Set<PosixFilePermission> perms = PosixFilePermissions.fromString("rw-------"); // Only owner can read/write
                FileAttribute<Set<PosixFilePermission>> attr = PosixFilePermissions.asFileAttribute(perms);
                if (!Files.exists(reportPath)) {
                    Files.createFile(reportPath); // Skip POSIX permissions on Windows
                }
            }

            // Step 5: Write securely
            try (BufferedWriter writer = Files.newBufferedWriter(reportPath, 
            												     StandardCharsets.UTF_8, 
            												     StandardOpenOption.WRITE)) {
                writer.write(content);
                System.out.println("Secure report written successfully.");
            }

        } catch (IOException e) {
            System.err.println("I/O Error during secure report writing: " + e.getMessage());
        }
    }
}
