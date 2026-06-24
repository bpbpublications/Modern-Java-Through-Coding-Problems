/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Task Dispatching System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Task PoJo
 */
package com.learning.java.chapter4;

public class Task {
    private final String taskId;
    private final String description;
    private final String createdByEmployeeId;

    public Task(String taskId, String description, String createdByEmployeeId) {
        this.taskId = taskId;
        this.description = description;
        this.createdByEmployeeId = createdByEmployeeId;
    }

    @Override
    public String toString() {
        return "[Task-" + taskId + "] by " + createdByEmployeeId + ": " + description;
    }
}
