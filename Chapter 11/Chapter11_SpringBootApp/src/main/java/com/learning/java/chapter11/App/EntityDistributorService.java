package com.learning.java.chapter11.App;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class EntityDistributorService {

    public void distribute() {
        System.out.println("---- Starting Batch Distribution Job ----");
        // Generate some sample entities
        List<Entity> entities = List.of(
                new Entity(UUID.randomUUID().toString(), "Company", "AAPL", "USA"),
                new Entity(UUID.randomUUID().toString(), "Fund", "INFY", "India"),
                new Entity(UUID.randomUUID().toString(), "ETF", "SPY", "USA"),
                new Entity(UUID.randomUUID().toString(), "Bond", "TCSB", "India")
        );
        
        for (Entity entity : entities) {
            System.out.println("Distributing: " + entity);
            try {
                Thread.sleep(400); // simulate small delay
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }      
        System.out.println("---- Batch Job Completed Successfully ----");
    }
}
