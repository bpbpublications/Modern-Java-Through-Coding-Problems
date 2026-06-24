package com.learning.java.chapter8.FileAutomation;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;

import org.apache.commons.io.FileUtils;

public class LogFileRotationDemo {

    private static final String LOG_DIR = "logs";              // directory for logs
    private static final String ARCHIVE_DIR = "logs/archive";  // archive location
    private static final long MAX_LOG_SIZE = 5 * 1024;         // 5 KB for demo, adjust in production
    private static final int RETENTION_DAYS = 7;               // keep archives for 7 days

    public static void main(String[] args) throws IOException {
        File logDir = new File(LOG_DIR);
        File archiveDir = new File(ARCHIVE_DIR);

        if (!logDir.exists()) logDir.mkdirs();
        if (!archiveDir.exists()) archiveDir.mkdirs();

        File activeLog = new File(logDir, "application.log");

        // --- Step 1: Write sample logs ---
        FileUtils.writeStringToFile(activeLog, "Log entry at " + new Date() + "\n",
                StandardCharsets.UTF_8, true);

        // --- Step 2: Rotate if log exceeds size ---
        if (activeLog.length() > MAX_LOG_SIZE) {
            rotateLog(activeLog, archiveDir);
        }

        // --- Step 3: Cleanup old archives ---
        cleanupOldArchives(archiveDir, RETENTION_DAYS);

        System.out.println("[LogFileRotationDemo] Rotation and cleanup complete.");
    }

    // Rotate log: move to archive with timestamped name
    private static void rotateLog(File logFile, File archiveDir) throws IOException {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        File archivedFile = new File(archiveDir, "application_" + timestamp + ".log");
        FileUtils.moveFile(logFile, archivedFile);
        System.out.println("[LogFileRotationDemo] Rotated log -> " + archivedFile.getName());
    }

    // Cleanup old archived logs
    private static void cleanupOldArchives(File archiveDir, int retentionDays) {
        long cutoff = System.currentTimeMillis() - (retentionDays * 24L * 60L * 60L * 1000L);
        Collection<File> oldFiles = FileUtils.listFiles(archiveDir, new String[]{"log"}, false);

        for (File file : oldFiles) {
            if (file.lastModified() < cutoff) {
                if (file.delete()) {
                    System.out.println("[LogFileRotationDemo] Deleted old archive -> " + file.getName());
                }
            }
        }
    }
}
