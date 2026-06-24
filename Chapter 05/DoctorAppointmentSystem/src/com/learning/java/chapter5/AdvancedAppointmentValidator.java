/**
 * Chapter 5: Handling Files, Data, and Date-Time 
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * AdvancedAppointmentValidator
 */
package com.learning.java.chapter5;

import java.time.LocalDate;
import java.time.Period;
import java.time.Year;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;

public class AdvancedAppointmentValidator {

    // Validates if appointment is at least 24 hours from current time in doctor's zone
    public static boolean isBookingAllowed(ZonedDateTime appointmentTime, ZoneId doctorZone) {
        ZonedDateTime now = ZonedDateTime.now(doctorZone);
        long hoursBetween = ChronoUnit.HOURS.between(now, appointmentTime);
        return hoursBetween >= 24;
    }

    // Returns a follow-up date 1 month later
    public static LocalDate getNextFollowUpDate(LocalDate currentDate) {
        return currentDate.plus(Period.ofMonths(1));
    }

    // Returns next Feb 29 visit, accounting for leap years
    public static LocalDate getNextLeapYearVisit(LocalDate visitDate) {
        int year = visitDate.getYear();
        while (!Year.isLeap(year)) {
            year++;
        }
        return LocalDate.of(year, 2, 29);
    }
}
