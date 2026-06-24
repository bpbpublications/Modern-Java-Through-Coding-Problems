/**
 * Chapter 6: Database connectivity with JDBC, NoSQL, ORM, Cloud - Robust JDBC Application
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 */
package com.learning.java.chapter6;

public class RunDriverApp 
{
    public static void main(String[] args) 
    {
    	System.out.println("**** Managing Driver Profiles in a Logistics System ****");
        DriverProfileManager manager = new DriverProfileManager();

        // Create operation
        manager.initializeDatabase();
        
        // Insert operation
        manager.insertDriver("Nishant Raj", "MH12AB1234", 5);
        manager.insertDriver("Parag Sinha", "DL09CD4321", 3);

        // Read operation
        manager.readAllDrivers();

        // Update operation
        manager.updateExperience("MH12AB1234", 6);

        manager.readAllDrivers();

        // Delete operation	
        manager.deleteDriver("DL09CD4321");

        manager.readAllDrivers();
    }
}
