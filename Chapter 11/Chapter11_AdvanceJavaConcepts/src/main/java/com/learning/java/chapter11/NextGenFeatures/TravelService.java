package com.learning.java.chapter11.NextGenFeatures;

import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class TravelService {

    private static final ExecutorService executor = Executors.newFixedThreadPool(4);
    private static final Random random = new Random();

    public CompletableFuture<String> getFlightDetails(String destination) {
        return CompletableFuture.supplyAsync(() -> {
            simulateDelay("flight details");
            return "Flight booked to " + destination + " via AirConnect";
        }, executor);
    }
    
    // async method for dependent chaining
    public CompletableFuture<String> getBoardingPass(String flightInfo) {
        return CompletableFuture.supplyAsync(() -> {
            System.out.println("Issuing boarding pass");
            return "Boarding Pass: QR-98444 for -> " + flightInfo;
        }, executor);
    }


    public CompletableFuture<String> getHotelDetails(String destination) {
        return CompletableFuture.supplyAsync(() -> {
            simulateDelay("hotel details from "+destination);
            return "Hotel reserved at Grand Palace in -" + destination;
        }, executor);
    }

    public CompletableFuture<String> getWeatherForecast(String destination) {
        return CompletableFuture.supplyAsync(() -> {
            simulateDelay("weather data");
            return "Expected weather in " + destination + ": " + (20 + random.nextInt(10)) + "°C, Sunny";
        }, executor);
    }

    public CompletableFuture<String> getCarRentalDetails(String destination) {
        return CompletableFuture.supplyAsync(() -> {
            simulateDelay("car rental info");
            return "Car rental confirmed with ZoomCars at " + destination + " airport.";
        }, executor);
    }

    // Simulate network delay
    private void simulateDelay(String message) {
        try {
            System.out.println("Fetching "+message + " ....");
            int sleepTime = 1 + random.nextInt(10);
            TimeUnit.SECONDS.sleep(sleepTime);
            System.out.println(message+ " fetched in " + sleepTime +" sec");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void shutdown() {
        executor.shutdown();
    }
}

