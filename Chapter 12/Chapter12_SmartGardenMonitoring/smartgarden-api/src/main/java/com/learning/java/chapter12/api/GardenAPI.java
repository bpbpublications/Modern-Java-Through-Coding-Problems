package com.learning.java.chapter12.api;

import java.util.ArrayList;
import java.util.List;

import com.learning.java.chapter12.data.SensorData;
/**
 * Chapter 12: Deploying Java Applications - Preparing for deployment
 * 
 * Author: Gaurav Agarwal
 * Version: 1.2
 * 
 * Description: 
 * Garden API class
 */
public class GardenAPI {
    private static final List<SensorData> readings = new ArrayList<>();

    public void addReading(SensorData reading) {
        readings.add(reading);
        System.out.println("New reading: " + reading);
    }

    public List<SensorData> getAllReadings() {
        return List.copyOf(readings);
    }
    
    public String processData(SensorData data) {
        return String.format(
            "Soil=%s | Temperature=%.2f°C | Humidity=%d%% → System OK",
            data.getSensorId(), data.getTemperature(), data.getHumidity()
        );
    }
}
