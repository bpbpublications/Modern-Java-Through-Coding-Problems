package com.learning.java.chapter12.data;

import java.time.LocalDateTime;
/**
 * Chapter 12: Deploying Java Applications - Preparing for deployment
 * 
 * Author: Gaurav Agarwal
 * Version: 1.2
 * 
 * Description: 
 * Sensor Data PoJo class
 */
public class SensorData {
    private final String sensorId;
    private final double temperature;
    private final double humidity;
    private final LocalDateTime timestamp;

    public SensorData(String sensorId, double temperature, double humidity) {
        this.sensorId = sensorId;
        this.temperature = temperature;
        this.humidity = humidity;
        this.timestamp = LocalDateTime.now();
    }

    public String getSensorId() { return sensorId; }
    public double getTemperature() { return temperature; }
    public double getHumidity() { return humidity; }
    public LocalDateTime getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return "SensorReading[" + sensorId + ", temp=" + temperature +
               ", humidity=" + humidity + ", time=" + timestamp + "]";
    }
}

