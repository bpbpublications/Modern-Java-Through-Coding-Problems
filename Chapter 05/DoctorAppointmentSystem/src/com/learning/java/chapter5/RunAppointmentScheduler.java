/**
 * Chapter 5: Handling Files, Data, and Date-Time 
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Appointment Scheduler
 */
package com.learning.java.chapter5;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class RunAppointmentScheduler {

    public static void main(String[] args) {
        // Formatter for pretty printing
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a z");

        // Step 1: Doctor defines slots in their time zones
        LocalDateTime indiaTime = LocalDateTime.parse("2025-08-10T15:30");
        AppointmentSlot slot1 = new AppointmentSlot("Dr. Ashok Mehta", indiaTime, ZoneId.of("Asia/Kolkata"));

        LocalDateTime londonTime = LocalDateTime.of(2025, Month.FEBRUARY, 28, 10, 0); 
        AppointmentSlot slot2 = new AppointmentSlot("Dr. Smita Gupta", londonTime, ZoneId.of("Europe/London"));

        // Step 2: Patients in different time zones book appointments
        AppointmentBooking booking1 = new AppointmentBooking("Michael Thomas", slot1, ZoneId.of("America/New_York"));
        AppointmentBooking booking2 = new AppointmentBooking("Andy Andersson", slot2, ZoneId.of("Europe/Stockholm"));

        // Step 3: Print confirmations
        booking1.printConfirmation();
        System.out.println();
        booking2.printConfirmation();

        // Additional Example: Show UTC Instant and LocalDateTime from it
        Instant now = Instant.now();
        System.out.println("\n[System Timestamp in UTC]: " + now);

        ZonedDateTime zonedNow = ZonedDateTime.now(ZoneId.of("UTC"));
        System.out.println(zonedNow.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm z")));

    }
}




