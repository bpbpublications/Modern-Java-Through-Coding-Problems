/**
 * Chapter 4: Implementing Data Structures Using Java Collections - List interface
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * List oriented daily work planner
 */
package com.learning.java.chapter4;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;

public class ListUseCaseDemo {
    public static void main(String[] args) {

        // Use Case 1: ArrayList for fast random access and read-heavy lists
        System.out.println("\n**** ArrayList for Daily Reports");
        DailyWorkPlanner reportPlanner = new DailyWorkPlanner(new ArrayList<>());
        reportPlanner.addInitialTasks();    // Random access used for reports display
        reportPlanner.updateTasks();        // Frequent get/set
        reportPlanner.traverseForward();
        reportPlanner.printAllTasks();

        // Use Case 2: LinkedList for frequent insertions/removals in middle or ends
        System.out.println("\n**** LinkedList for Dynamic Meeting Scheduler");
        DailyWorkPlanner meetingPlanner = new DailyWorkPlanner(new LinkedList<>());
        meetingPlanner.addInitialTasks();   // We'll insert/swap often
        meetingPlanner.swapTasks(1, 3);
        meetingPlanner.updateSubList(0, 2, "Board meeting");
        meetingPlanner.traverseForward();
        meetingPlanner.printAllTasks();

        // Use Case 3: Vector for legacy thread-safe applications
        System.out.println("\n**** Vector for Legacy Synchronized Workflow");
        DailyWorkPlanner legacyPlanner = new DailyWorkPlanner(new Vector<>());
        legacyPlanner.addInitialTasks();     // Thread-safe legacy workflow
        legacyPlanner.updateTasks();
        legacyPlanner.traverseBackward();    // Review previous logs
        legacyPlanner.printAllTasks();
    }
}
