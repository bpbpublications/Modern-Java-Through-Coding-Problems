package com.learning.java.chapter12.api;

import java.util.Scanner;

import com.learning.java.chapter12.data.SensorData;

public class SmartGardenServer {

    public static void main(String[] args) {
        GardenAPI service = new GardenAPI();
        Scanner sc = new Scanner(System.in);

        System.out.println("------ Smart Garden Monitoring Console ------");
        System.out.println("Enter sensor readings [ID Temp Humidity]. Type 'exit' to quit.");

        while (true) {
            System.out.print("> ");
            String input = sc.nextLine();
            if (input.equalsIgnoreCase("exit")) break;

            try {
                String[] parts = input.split("\\s+");
                String id = parts[0];
                double temp = Double.parseDouble(parts[1]);
                double hum = Double.parseDouble(parts[2]);
                service.addReading(new SensorData(id, temp, hum));
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
            }
        }

        System.out.println("\nAll collected readings:");
        service.getAllReadings().forEach(System.out::println);
        System.out.println("***************************************");
    }
}
