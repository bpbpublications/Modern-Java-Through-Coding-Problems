package com.learning.java.chapter8.FileAutomation;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.apache.commons.io.monitor.FileAlterationListenerAdaptor;
import org.apache.commons.io.monitor.FileAlterationMonitor;
import org.apache.commons.io.monitor.FileAlterationObserver;

public class ProdToDRSyncUtil {
    private static final String PROD_DIR = "C:/data/prod"; // Source
    private static final String DR_DIR = "D:/backup/dr";  // Target
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public static void main(String[] args) throws Exception 
    {
        File prodDir = new File(PROD_DIR);
        File drDir   = new File(DR_DIR);

        // Polling interval (e.g., every 10 seconds)
        long pollingInterval = TimeUnit.SECONDS.toMillis(10);

        // Observer for the production directory
        FileAlterationObserver observer = new FileAlterationObserver(prodDir);

        // Listener to handle events
        observer.addListener(new FileAlterationListenerAdaptor() {

            @Override
            public void onFileCreate(File file) {
                try {
                    File target = new File(drDir, relativePath(prodDir, file));
                    FileUtils.copyFile(file, target);
                    log("[FILE CREATE] " + file.getAbsolutePath());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFileChange(File file) {
                try {
                    File target = new File(drDir, relativePath(prodDir, file));
                    FileUtils.copyFile(file, target);
                    log("[FILE MODIFY] " + file.getAbsolutePath());
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFileDelete(File file) {
                try {
                    File target = new File(drDir, relativePath(prodDir, file));
                    FileUtils.deleteQuietly(target);
                    log("[FILE DELETE] " + file.getAbsolutePath());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onDirectoryCreate(File dir) {
                File target = new File(drDir, relativePath(prodDir, dir));
                target.mkdirs();
                log("[DIR CREATE] " + dir.getAbsolutePath());
            }

            @Override
            public void onDirectoryDelete(File dir) {
                File target = new File(drDir, relativePath(prodDir, dir));
                FileUtils.deleteQuietly(target);
                log("[DIR DELETE] " + dir.getAbsolutePath());
            }
        });

        // Create monitor with interval
        FileAlterationMonitor monitor = new FileAlterationMonitor(pollingInterval, observer);

        monitor.start(); // Start monitoring
        log("Polling based Monitoring Started - Syncing PROD → DR ****");
    }

    // Utility: compute relative path of a file against rootDir
    private static String relativePath(File rootDir, File file) {
        return rootDir.toURI().relativize(file.toURI()).getPath();
    }
    private static void log(String message) {
        String time = LocalDateTime.now().format(formatter);
        System.out.println("[" + time + "] " + message);
    }
}

