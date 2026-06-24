package com.learning.java.chapter8.FileAutomation;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;

/**
 * Demonstrates automating file operations like copy, move, and delete
 * using Apache Commons IO (FileUtils).
 *
 * Use case: Archiving and cleaning up old log files automatically.
 */
public class LogFileArchiver {

    private static final String LOG_DIR = "logs";
    private static final String ARCHIVE_DIR = "archive";
    private static final int DAYS_TO_KEEP = 7; // keep logs for 7 days

    public static void main(String[] args) {
        try {
            File logDir = new File(LOG_DIR);
            File archiveDir = new File(ARCHIVE_DIR);

            if (!logDir.exists()) {
                System.out.println("No logs found to archive.");
                return;
            }

            if (!archiveDir.exists()) {
                FileUtils.forceMkdir(archiveDir);
            }

            File[] logFiles = logDir.listFiles((dir, name) -> name.endsWith(".log"));
            if (logFiles == null || logFiles.length == 0) {
                System.out.println("No log files to archive.");
                return;
            }

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");

            for (File logFile : logFiles) {
                // Archive with timestamp in filename
                String newFileName = logFile.getName().replace(".log", "")
                        + "-" + LocalDate.now().format(formatter) + ".log";

                File archivedFile = new File(archiveDir, newFileName);

                // Move log file into archive folder
                FileUtils.moveFile(logFile, archivedFile);
                System.out.println("[Archived] " + logFile.getName() + " -> " + archivedFile.getPath());
            }

            // Cleanup: delete old archives beyond retention days
            File[] archivedFiles = archiveDir.listFiles((dir, name) -> name.endsWith(".log"));
            if (archivedFiles != null) {
                for (File archived : archivedFiles) {
                    long ageInDays = (System.currentTimeMillis() - archived.lastModified()) / (1000 * 60 * 60 * 24);
                    if (ageInDays > DAYS_TO_KEEP) {
                        FileUtils.forceDelete(archived);
                        System.out.println("[Deleted Old] " + archived.getName());
                    }
                }
            }

        } catch (IOException e) {
            System.err.println("Error while archiving logs: " + e.getMessage());
        }
    }
}
