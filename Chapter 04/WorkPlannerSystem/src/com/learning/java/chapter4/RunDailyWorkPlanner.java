/**
 * Chapter 4: Implementing Data Structures Using Java Collections - List interface
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Daily work planner
 */
package com.learning.java.chapter4;

import java.util.ArrayList;

public class RunDailyWorkPlanner {
    public static void main(String[] args) 
    {
        DailyWorkPlanner planner = new DailyWorkPlanner(new ArrayList<>());

        planner.addInitialTasks();
        planner.updateTasks();
        planner.swapTasks(1, 3);      // Swap two tasks
        planner.traverseForward();
        planner.traverseBackward();
        planner.updateSubList(0, 2, "Urgent client call");
        planner.printAllTasks();
    }
}
