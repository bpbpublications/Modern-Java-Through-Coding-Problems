package com.learning.java.chapter11.App;

import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@ApplicationScoped
public class InstrumentDistributorService {

    private final List<String> instrumentTypes = List.of("Equity", "Bond", "ETF", "Derivative");
    private final List<String> subTypes = List.of("Common Stock", "Corporate", "Index Fund", "Option");
    private final List<String> issuers = List.of("Apple Inc.", "Infosys Ltd.", "TCS Ltd.", "Reliance Industries");

    public void startRealTimeDistribution() {
        System.out.println("---- Starting Real-Time Instrument Distribution ----");
        Random random = new Random();

        int counter = 0;
        while (counter < 10) { // simulate 10 live updates
            String type = instrumentTypes.get(random.nextInt(instrumentTypes.size()));
            String subType = subTypes.get(random.nextInt(subTypes.size()));
            String issuer = issuers.get(random.nextInt(issuers.size()));

            Instrument instrument = new Instrument(
                UUID.randomUUID().toString(),
                type,
                subType,
                issuer
            );

            distribute(instrument);
            counter++;

            try {
                Thread.sleep(1000); // simulate 1-second live feed delay
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.println("---- Real-Time Stream Closed ----");
    }

    private void distribute(Instrument instrument) {
        System.out.println("Streaming Instrument -> " + instrument);
    }
}
