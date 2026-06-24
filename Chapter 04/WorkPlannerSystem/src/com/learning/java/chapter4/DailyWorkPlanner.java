/**
 * Chapter 4: Implementing Data Structures Using Java Collections - List interface
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Daily work planner
 */
package com.learning.java.chapter4;

import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

public class DailyWorkPlanner {
    private final List<String> tasks;

    public DailyWorkPlanner(List<String> tasks) {
        this.tasks = tasks;
    }

    public void addInitialTasks() {
        tasks.add("Write requirement");
        tasks.add("Review Design");
        tasks.add("Scrum Meeting");
        tasks.add("Code Implementation");
        tasks.add("Meeting with DevOps Team");
        tasks.add("Code Review");
        tasks.add("Submit Weekly report");
    }

    public void updateTasks() {
        tasks.set(2, "Client Meeting"); 		// Replacing "Scrum Meeting"
        tasks.add(4, "Meeting with QA Team");  // Insert in middle
        tasks.remove(0);              		  // Remove first task
    }

    public void swapTasks(int i, int j) {
        Collections.swap(tasks, i, j);
    }

    public void traverseForward() {
        System.out.println("Forward traversal:");
        ListIterator<String> iterator = tasks.listIterator();
        while (iterator.hasNext()) {
            System.out.println("- " + iterator.next());
        }
    }

    public void traverseBackward() {
        System.out.println("Backward traversal:");
        ListIterator<String> iterator = tasks.listIterator(tasks.size());
        while (iterator.hasPrevious()) {
            System.out.println("- " + iterator.previous());
        }
    }

    public void updateSubList(int from, int to, String newTask) {
        List<String> sub = tasks.subList(from, to);
        sub.set(0, newTask);
        System.out.println("**** Sub Task List **** ");
        sub.forEach(System.out::println);
    }

    public void printAllTasks() {
        System.out.println("**** Updated Full Task List **** ");
        tasks.forEach(System.out::println);
    }
}
