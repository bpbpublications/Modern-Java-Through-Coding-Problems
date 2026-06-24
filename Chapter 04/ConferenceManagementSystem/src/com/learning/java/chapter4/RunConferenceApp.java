/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Sets
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Conference Application
 */
package com.learning.java.chapter4;

public class RunConferenceApp {
    public static void main(String[] args) {
        ConferenceAttendeeManager manager = new ConferenceAttendeeManager();

        Attendee a1 = new Attendee("Alice", "alice@example.com");
        Attendee a2 = new Attendee("Bob", "bob@example.com");
        Attendee a3 = new Attendee("Alice", "alice@example.com"); // Duplicate email

        manager.registerAttendee(a1);
        manager.registerAttendee(a2);
        manager.registerAttendee(a3); // Should not be added

        manager.printAllAttendees();

        System.out.println("Is Alice registered? " + manager.isRegistered(a1));
        manager.removeAttendee(a1);
        System.out.println("Is Alice still registered? " + manager.isRegistered(a1));
    }
}
