package com.learning.java.chapter11.NextGenFeatures;

import java.util.concurrent.CompletableFuture;

public class SmartTripPlannerApp {

    public static void main(String[] args) {
        TravelService service = new TravelService();
        String destination = "Bali";

        System.out.println("-------- Personalized Smart Trip to " + destination + "--------");

        // Step 1: Book flight, then fetch boarding pass asynchronously
        CompletableFuture<String> flightWithPass = 
        							service.getFlightDetails(destination)
        							.thenCompose(flightInfo -> service.getBoardingPass(flightInfo));

        
        // Step 2: Fetch hotels from two sources to simulate fastest provider (anyOf)
        CompletableFuture<String> hotelA = service.getHotelDetails("Expedia: for "+destination);
        CompletableFuture<String> hotelB = service.getHotelDetails("Booking.com: for "+destination);
        CompletableFuture<Object> fastestHotel = CompletableFuture.anyOf(hotelA, hotelB)
                .thenApply(result -> "Fastest hotel response: " + result);
        
        CompletableFuture<String> weather = service.getWeatherForecast(destination);
        CompletableFuture<String> car = service.getCarRentalDetails(destination);

        // Combine results from multiple futures
        CompletableFuture<String> travelPlan = flightWithPass
                .thenCombine(fastestHotel, (f, h) -> f + "\n" + h)
                .thenCombine(weather, (plan, w) -> plan + "\n" + w)
                .thenCombine(car, (plan, c) -> plan + "\n" + c)
                .thenApply(plan -> plan + "\n\n✅ Trip Planning Complete!");

        // Step 5: Add intermediate combined summary using thenAcceptBoth
        flightWithPass.thenAcceptBoth(fastestHotel,
                (f, h) -> System.out.println("Quick Summary:\n" + f + "\n" + h + "\n"));

        
        // Add error handling
        CompletableFuture<String> safePlan = travelPlan
                .exceptionally(ex -> "❌ Failed to plan trip: " + ex.getMessage());

        // Display final output
        safePlan.thenAccept(System.out::println);

        // Ensure main thread waits for completion
        safePlan.join();

        service.shutdown();
        System.out.println("All tasks finished.");
    }
}

