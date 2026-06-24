package com.learning.java.chapter2;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoggerUtility {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm:ss a");

    public static void info(String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.println("[" + timestamp + "] INFO: " + message);
    }

    public static void separator() {
        System.out.println("----------------------------------------------");
    }

    public static void title(String message) {
        separator();
        info(message);
        separator();
    }
}



