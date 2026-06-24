package com.learning.java.chapter8.TaskScheduling;

import java.io.File;
import java.util.TimerTask;

public class TaskCleanupUsingTimer extends TimerTask {
    private final File tempDir;
    private final long expiryMillis; // files older than this will be deleted

    public TaskCleanupUsingTimer(File tempDir, long expiryMillis) {
        this.tempDir = tempDir;
        this.expiryMillis = expiryMillis;
    }

    @Override
    public void run() {
        System.out.println("\n[Cleanup Triggered] Checking for temp files...");
        File[] files = tempDir.listFiles();

        if (files == null || files.length == 0) {
            System.out.println("No temp files found.");
            return;
        }

        long now = System.currentTimeMillis();
        int deletedCount = 0;
        long freedSpace = 0;

        for (File file : files) {
            long age = now - file.lastModified();
            if (age >= expiryMillis) {
                long fileSize = file.length();
                if (file.delete()) {
                    deletedCount++;
                    freedSpace += fileSize;
                    System.out.println("Deleted: " + file.getName() + " (Age: " + age / 1000 + "s)");
                } else {
                    System.out.println("Failed to delete: " + file.getName());
                }
            } else {
                System.out.println("Skipped (not old enough): " + file.getName());
            }
        }

        System.out.println("[Cleanup Summary] Deleted " + deletedCount 
            + " file(s), Freed space: " + freedSpace + " bytes");
    }
}
