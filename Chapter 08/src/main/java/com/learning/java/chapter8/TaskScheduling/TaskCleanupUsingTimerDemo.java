package com.learning.java.chapter8.TaskScheduling;
import java.util.Timer;

public class TaskCleanupUsingTimerDemo {
    public static void main(String[] args) throws Exception {
        
    	System.out.println("\n[Clean-Up Utility Started]");
    	// Setup a temporary directory
       //TempFileGenerator generator = new TempFileGenerator("tempFiles");
        TempFileGenerator generator = new TempFileGenerator("D:\\TempFiles");

        System.out.println("\n[Create some temp files for demo]");
        generator.createTempFile("temp1.log");
        generator.createTempFile("temp2.tmp");
        generator.createTempFile("cache1.tmp");

        // Create Timer
        Timer timer = new Timer();

        // Schedule cleanup: start after 4 seconds, repeat every 8 seconds
        timer.scheduleAtFixedRate(new TaskCleanupUsingTimer(generator.getTempDir(), 10000), 3000, 7000);

        // Let it run for 25 seconds before stopping
        Thread.sleep(20000);

        System.out.println("\n[Clean-Up Utility  Stopped]");
        timer.cancel();
    }
}
