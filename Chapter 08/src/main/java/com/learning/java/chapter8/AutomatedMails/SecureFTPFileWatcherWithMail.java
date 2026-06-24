package com.learning.java.chapter8.AutomatedMails;

import static java.nio.file.StandardWatchEventKinds.ENTRY_CREATE;

import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import jakarta.mail.MessagingException;

public class SecureFTPFileWatcherWithMail {

    // === Configurable constants ===
    private static final Path INPUT_DIR = Paths.get("C:/data/prod/ftp/Incoming");
    private static final Path PROCESSED_DIR = Paths.get("C:/data/prod/ftp/Processed");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final ExecutorService FILE_PROCESSOR_POOL = Executors.newFixedThreadPool(4); // For parallel processing

    private static final String MAIL_FROM = "noreply@bank.com";
    private static final String MAIL_TO = "Support-team@bank.com";

    public static void main(String[] args) {
        try {
            log("**** Event based Monitoring Started ****");
            Files.createDirectories(PROCESSED_DIR);

            WatchService watchService = FileSystems.getDefault().newWatchService();
            INPUT_DIR.register(watchService, ENTRY_CREATE);

            log("[Monitoring Dir] " + INPUT_DIR.toAbsolutePath());
            EmailService.setupMail();
            while (true) {
                WatchKey key = watchService.take(); // Blocks until event arrives
                for (WatchEvent<?> event : key.pollEvents()) {
                    if (event.kind() == ENTRY_CREATE) {
                        Path filename = (Path) event.context();
                        Path fullPath = INPUT_DIR.resolve(filename);

                        log("[NEW FILE] " + fullPath);
                        EmailService.sendMail(MAIL_FROM, MAIL_TO, 
                    			"New File received: " + filename, 
                                "New file " + filename + " has received at " 
                                        + TIME_FORMATTER.format(LocalDateTime.now()));

                        // Process file asynchronously
                        FILE_PROCESSOR_POOL.submit(() -> processFile(fullPath));
                    }
                }

                boolean valid = key.reset();
                if (!valid) {
                    log("[Error] WatchKey no longer valid. Stopping watcher.");
                    break;
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log("[Info] Watcher interrupted. Exiting...");
        } catch (IOException e) {
            log("[I/O error] " + e.getMessage());
        } catch (MessagingException e) {
        	log("[Mail sending error] " + e.getMessage());
		} finally {
            shutdown();
        }
    }

    private static void processFile(Path file) {
        try {
            log("[PARSING] " + file);
            Thread.sleep(8000); // Fake processing delay

            Path target = PROCESSED_DIR.resolve(file.getFileName());
            Files.move(file, target, StandardCopyOption.REPLACE_EXISTING);

            log("[FILE MOVE] " + target);

            // Send email after parsing
            EmailService.sendMail(MAIL_FROM, MAIL_TO, 
            			"File Processed: " + target.getFileName(), 
                        "The file " + target.toAbsolutePath() + " has been processed and moved at " 
                                + TIME_FORMATTER.format(LocalDateTime.now()));
        } catch (IOException | MessagingException | InterruptedException e) {
            log("Error processing file " + file + ": " + e.getMessage());
        }
    }


    private static void shutdown() {
        FILE_PROCESSOR_POOL.shutdownNow();
        log("Shutting down file watcher.");
    }

    private static void log(String message) {
        System.out.println("[" + TIME_FORMATTER.format(LocalDateTime.now()) + "] " + message);
    }
}
