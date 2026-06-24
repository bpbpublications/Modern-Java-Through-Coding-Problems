package com.learning.java.chapter12.ui;


import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.learning.java.chapter12.api.GardenAPI;
import com.learning.java.chapter12.data.SensorData;

public class DashboardServlet extends HttpServlet {
    private final GardenAPI service = new GardenAPI();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        resp.setContentType("text/plain");
        // Simulate multiple smart sensors sending data   
        service.addReading(new SensorData("SoilSensor-1", 24.5, 45.0));     // Soil temperature and moisture
        service.addReading(new SensorData("HumiditySensor-1", 25.2, 65.0)); // Air humidity
        service.addReading(new SensorData("LightSensor-1", 30.0, 70.0));    // Sunlight intensity
        service.addReading(new SensorData("WaterTankSensor", 27.0, 55.0));  // Water level & temperature
        service.addReading(new SensorData("WebSensor", 25.0, 50.0));        // Default web sensor reading
        
        // Print consolidated dashboard data
        resp.getWriter().println("**** Smart Garden Dashboard Readings ****\n");
        resp.getWriter().println("-----------------------------------------------------");
        service.getAllReadings().forEach(data -> {
            try {
                resp.getWriter().println(data);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
        resp.getWriter().println("-----------------------------------------------------");
        resp.getWriter().println("Total Active Sensors: " + service.getAllReadings().size());
    }
}
