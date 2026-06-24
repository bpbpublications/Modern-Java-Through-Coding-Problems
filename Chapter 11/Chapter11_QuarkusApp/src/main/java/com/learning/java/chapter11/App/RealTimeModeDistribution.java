package com.learning.java.chapter11.App;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class RealTimeModeDistribution {

    public static void main(String[] args) {
        Quarkus.run(AppRunner.class, args);
    }

    public static class AppRunner implements QuarkusApplication {

        @Inject
        InstrumentDistributorService distributorService;

        @Override
        public int run(String... args) throws Exception {
            System.out.println("**** Starting Quarkus Real-Time Distribution Application ****");
            distributorService.startRealTimeDistribution();
            System.out.println("**** Quarkus Real-Time Distribution Stopped ****");
            return 0;
        }
    }
}
