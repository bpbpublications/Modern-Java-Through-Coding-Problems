/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Task Dispatching System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Task Manager Application
 */
package com.learning.java.chapter4;

import java.util.List;

public class TaskSystemRunner {
    public static void main(String[] args) throws InterruptedException {
        EmployeeSessionManager sessionManager = new EmployeeSessionManager();
        sessionManager.login("E001", "Sudhir");
        sessionManager.login("E002", "Sudha");
        sessionManager.login("E003", "Pramod");
        sessionManager.login("E004", "Alka");

        List<RestaurantEmployee> employees = sessionManager.getActiveEmployees();

        TaskLogger logger = new TaskLogger();
        TaskDispatcher dispatcher = new TaskDispatcher(logger);
        dispatcher.startWorker();

        // Submit tasks using RestaurantEmployee objects
        int taskNumber = 1;
        for (RestaurantEmployee emp : employees) {
            for (int i = 0; i < 2; i++) {
                String taskId = "T" + (taskNumber++);
                String description = "Handle update for " + emp.getName();
                dispatcher.submitTask(new Task(taskId, description, emp.getEmployeeId()));
                Thread.sleep(200);
            }
        }

        Thread.sleep(4000);
        logger.printLogs();
    }
}

