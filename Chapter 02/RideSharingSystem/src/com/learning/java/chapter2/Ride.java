package com.learning.java.chapter2;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ride {
    private User rider;
    private User driver;
    private String from;
    private String to;

    public Ride(User rider, User driver, String from, String to) {
        this.rider = rider;
        this.driver = driver;
        this.from = from;
        this.to = to;
    }

    public void start() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");

        System.out.println("---------- Ride Details ----------");
        System.out.println("Rider      : " + rider.getName());
        System.out.println("Driver     : " + driver.getName());
        System.out.println("From       : " + from);
        System.out.println("To         : " + to);
        System.out.println("Start Time : " + now.format(formatter));
        System.out.println("----------------------------------");    }
    
    public void start_v2() {
    	LoggerUtility.title("Ride Started");
    	LoggerUtility.info("Rider: " + rider.getName());
    	LoggerUtility.info("Driver: " + driver.getName());
    	LoggerUtility.info("From : " + from);
    	LoggerUtility.info("To   : " + to);
    	LoggerUtility.separator();
    }
}

