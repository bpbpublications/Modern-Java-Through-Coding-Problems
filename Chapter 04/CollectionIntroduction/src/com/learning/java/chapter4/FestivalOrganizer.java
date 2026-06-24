/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Intro
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Festival Organizer
 */
package com.learning.java.chapter4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class FestivalOrganizer {
    public static void main(String[] args) 
    {
        // List of performers (ordered, allows duplicates)
        List<String> performers = new ArrayList<>();
        performers.add("Band A");
        performers.add("DJ X");
        performers.add("Band A"); // duplicate allowed
        performers.addAll(Arrays.asList("Singer Y", "Dance"));

        // Set of unique attendees
        Set<String> attendees = new HashSet<>();
        attendees.add("attendee001");
        attendees.add("attendee002");
        attendees.add("attendee003");
        attendees.addAll(Arrays.asList("attendee004", "attendee001")); // duplicate ignored

        // Map of artist to stage/time slot
        Map<String, String> stageSchedule = new HashMap<>();
        stageSchedule.put("Band A", "Stage1:6PM");
        stageSchedule.put("DJ X", "Stage2:8PM");

        Map<String, String> newSlots = Map.of(
            "Singer Y", "Stage1:9PM",
            "Dance", "Stage3:10PM"
        );
        stageSchedule.putAll(newSlots);

        // Utility checks
        System.out.println("**** Annual Musical Festival ****");
        System.out.println("Total performers: " + performers.size());
        System.out.println("Attendees empty? " + attendees.isEmpty());
        System.out.println("All guests present? " + attendees.containsAll(Arrays.asList("attendee001", "attendee002")));

        // Output
        System.out.println("Performers: " + performers);
        System.out.println("Attendees: " + attendees);
        System.out.println("Stage Schedule: " + stageSchedule);
    }
}

