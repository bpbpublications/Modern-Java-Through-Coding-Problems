package com.learning.java.chapter4;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class ListComparisonDemo {
    public static void main(String[] args) {
        testPlanner("ArrayList", new ArrayList<>());
        testPlanner("LinkedList", new LinkedList<>());
        testPlanner("Vector", new Vector<>());
    }

    private static void testPlanner(String type, List<String> taskList) {
        System.out.println("\n**** " + type + " Demo ****");

        DailyWorkPlanner planner = new DailyWorkPlanner(taskList);
        planner.addInitialTasks();
        planner.updateTasks();
        planner.traverseForward();
        planner.printAllTasks();
    }
}
