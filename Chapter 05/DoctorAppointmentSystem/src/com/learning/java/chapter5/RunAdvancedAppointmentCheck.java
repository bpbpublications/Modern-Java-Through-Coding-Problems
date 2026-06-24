/**
 * Chapter 5: Handling Files, Data, and Date-Time 
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Advanced Appointment Check
 */
package com.learning.java.chapter5;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;

public class RunAdvancedAppointmentCheck {
    public static void main(String[] args) 
    {
    	System.out.println("**** Advance Appointment checker ****");
        // Doctor defines appointment time in their local time
        LocalDateTime slotDateTime = LocalDateTime.parse("2025-10-25T10:00");
        ZoneId doctorZone = ZoneId.of("Europe/London");
        AppointmentSlot slot = new AppointmentSlot("Dr. Amit Patel", slotDateTime, doctorZone);

        // Validate minimum booking window (24 hrs)
        boolean valid = AdvancedAppointmentValidator.isBookingAllowed(slot.getSlotDateTime(), doctorZone);
        System.out.println("Booking valid (>=24hrs notice): " + valid);

        // Calculate follow-up date
        LocalDate followUp = AdvancedAppointmentValidator.getNextFollowUpDate(slot.getSlotDateTime().toLocalDate());
        System.out.println("Follow-up scheduled on: " + followUp);

        // Check leap year visit
        LocalDate leapVisit = AdvancedAppointmentValidator.getNextLeapYearVisit(LocalDate.of(2025, 2, 28));
        System.out.println("Next Feb 29 visit: " + leapVisit);
    }
}
