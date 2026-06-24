/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Sets
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Conference Attendee Manager
 */
package com.learning.java.chapter4;

import java.util.HashSet;
import java.util.Set;

public class ConferenceAttendeeManager {
    private final Set<Attendee> registeredAttendees = new HashSet<>();

    public boolean registerAttendee(Attendee attendee) {
        return registeredAttendees.add(attendee);  // Add only if not already present
    }

    public boolean removeAttendee(Attendee attendee) {
        return registeredAttendees.remove(attendee);
    }

    public boolean isRegistered(Attendee attendee) {
        return registeredAttendees.contains(attendee);
    }

    public void printAllAttendees() {
        System.out.println("Registered Attendees:");
        for (Attendee a : registeredAttendees) {
            System.out.println("- " + a);
        }
    }

    public Set<Attendee> getAllAttendees() {
        return registeredAttendees;
    }
}

