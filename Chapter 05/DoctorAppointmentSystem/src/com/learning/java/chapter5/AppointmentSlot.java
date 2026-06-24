/**
 * Chapter 5: Handling Files, Data, and Date-Time 
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * AppointmentSlot
 */
package com.learning.java.chapter5;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class AppointmentSlot 
{
    private String 			doctorName;
    private ZonedDateTime 	slotDateTime; // In doctor's time zone

    public AppointmentSlot(String 		 doctorName, 
    					   LocalDateTime localDateTime,
    					   ZoneId 		 doctorZone) 
    {
        this.doctorName = doctorName;
        this.slotDateTime = ZonedDateTime.of(localDateTime, doctorZone);
    }

    public ZonedDateTime getSlotDateTime() {
        return slotDateTime;
    }

    public String getDoctorName() {
        return doctorName;
    }

    // Convert slot time to patient zone
    public ZonedDateTime getSlotInPatientZone(ZoneId patientZone) {
        return slotDateTime.withZoneSameInstant(patientZone);
    }
}
