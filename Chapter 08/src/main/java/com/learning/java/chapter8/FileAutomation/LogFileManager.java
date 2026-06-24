package com.learning.java.chapter8.FileAutomation;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;

import org.apache.commons.io.FileUtils;

/**
 * Demonstrates automating file operations for:
 * 1. Log rotation in production systems
 * 2. Archiving and cleaning up old log files
 */
public class LogFileManager {

    private final File logDir;
    private final File archiveDir;
    private final int archiveThresholdDays; // e.g., 30 days
    private final int deleteThresholdDays;  // e.g., 90 days

    public LogFileManager(String logPath, String archivePath,
                          int archiveThresholdDays, int deleteThresholdDays) {
        this.logDir = new File(logPath);
        this.archiveDir = new File(archivePath);
        this.archiveThresholdDays = archiveThresholdDays;
        this.deleteThresholdDays = deleteThresholdDays;
    }

    /**
     * Performs log rotation: renames current app.log into timestamped archive file.
     */
    public void rotateLogFile(String logFileName) throws IOException {
        File logFile = new File(logDir, logFileName);
        if (logFile.exists() && logFile.length() > 0) {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            File rotatedFile = new File(archiveDir, logFileName.replace(".log", "-" + timestamp + ".log"));

            FileUtils.moveFile(logFile, rotatedFile);
            FileUtils.writeStringToFile(logFile, "", StandardCharsets.UTF_8); // start fresh log

            System.out.println("[LogFileManager] Rotated " + logFile.getName() + " to " + rotatedFile.getName());
        } else {
            System.out.println("[LogFileManager] No rotation needed (log missing or empty).");
        }
    }

    /**
     * Moves old log files to archive directory and deletes files older than deleteThresholdDays.
     */
    public void archiveAndCleanup() throws IOException {
        long now = System.currentTimeMillis();

        // Find all .log files in logDir
        Collection<File> files = FileUtils.listFiles(logDir, new String[]{"log"}, false);

        for (File file : files) {
            long ageInDays = (now - file.lastModified()) / (1000 * 60 * 60 * 24);

            if (ageInDays >= deleteThresholdDays) {
                FileUtils.forceDelete(file);
                System.out.println("[LogFileManager] Deleted old log: " + file.getName());
            } else if (ageInDays >= archiveThresholdDays) {
                FileUtils.moveFileToDirectory(file, archiveDir, true);
                System.out.println("[LogFileManager] Archived log: " + file.getName());
            }
        }
    }

    public static void main(String[] args) throws IOException {
        // Example setup
        String logPath = "logs";
        String archivePath = "logs/archive";

        LogFileManager manager = new LogFileManager(logPath, archivePath, 30, 90);

        // Simulate rotation
        manager.rotateLogFile("app.log");

        // Perform archiving and cleanup
        manager.archiveAndCleanup();
    }
}
