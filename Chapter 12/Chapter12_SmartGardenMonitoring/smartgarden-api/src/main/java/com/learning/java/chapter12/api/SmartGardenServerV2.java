package com.learning.java.chapter12.api;

import java.io.InputStream;
import java.util.Properties;

public class SmartGardenServerV2 {
    public static void main(String[] args) throws Exception {
        String env = System.getProperty("env", "dev"); // pass -Denv=prod to switch
        Properties config = new Properties();

        try (InputStream in = SmartGardenServerV2.class.getClassLoader().getResourceAsStream( env + ".properties")) {
            if (in == null) {
                throw new RuntimeException("Could not find resource/resource/" + env + ".properties");
            }
            config.load(in);
        }

        System.out.println("**** Smart Garden Monitoring System ****");
        System.out.println("Running in mode: " + config.getProperty("app.mode"));
        System.out.println("Database: " + config.getProperty("database.url"));
        System.out.println("Refresh Interval: " + config.getProperty("refresh.interval") + "s");
    }
}
