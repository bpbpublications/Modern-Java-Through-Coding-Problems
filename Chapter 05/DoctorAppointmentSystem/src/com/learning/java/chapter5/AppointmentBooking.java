/**
 * Chapter 5: Handling Files, Data, and Date-Time 
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * AppointmentBooking
 */
package com.learning.java.chapter5;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class AppointmentBooking 
{
    private String appointmentId;
    private String patientName;
    private String doctorName;
    private ZonedDateTime appointmentTime; 	 // Time in doctor's zone
    private Instant bookingTimestamp; 		// UTC

    public AppointmentBooking(String 			patientName, 
    						  AppointmentSlot 	slot, 
    						  ZoneId 			patientZone) 
    {
        this.appointmentId = UUID.randomUUID().toString();
        this.patientName = patientName;
        this.doctorName = slot.getDoctorName();
        this.appointmentTime = slot.getSlotInPatientZone(patientZone);
        this.bookingTimestamp = Instant.now(); // Time of booking in UTC
    }

    public void printConfirmation() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm z");
        System.out.println("**** Appointment Confirmation **** ");
        System.out.println("ID: " + appointmentId);
        System.out.println("Doctor: " + doctorName);
        System.out.println("Patient: " + patientName);
        System.out.println("Appointment Time (Patient's Local Time): " + fmt.format(appointmentTime));
        System.out.println("Booked At (UTC): " + bookingTimestamp);
    }
}
