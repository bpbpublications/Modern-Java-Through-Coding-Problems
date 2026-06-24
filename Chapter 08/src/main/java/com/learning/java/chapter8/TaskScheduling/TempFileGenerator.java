package com.learning.java.chapter8.TaskScheduling;

import java.io.File;
import java.io.IOException;

public class TempFileGenerator {
    private final File tempDir;

    public TempFileGenerator(String dirPath) {
        this.tempDir = new File(dirPath);
        if (!tempDir.exists()) {
            tempDir.mkdirs();
        }
    }

    public void createTempFile(String fileName) throws IOException {
        File file = new File(tempDir, fileName);
        if (file.createNewFile()) {
            System.out.println("Created: " + file.getAbsolutePath());
        }
    }

    public File getTempDir() {
        return tempDir;
    }
}
