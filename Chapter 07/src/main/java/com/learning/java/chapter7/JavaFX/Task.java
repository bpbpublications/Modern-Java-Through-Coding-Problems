package com.learning.java.chapter7.JavaFX;

import java.util.Objects;

/**
 * Chapter 7: Build and Test CRUD Applications CLI to GUI - Used across multiple classes
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description: Represents a Task entity used in the Task Management / Expense Tracking
 * application. This class acts as a simple data model (POJO) that encapsulates
 * task-related details such as task ID, title, description, and current status.
 * 
 * This class supports basic CRUD operations by providing constructors, getters, setters and an
 * overridden toString() method for debugging and logging purposes.
 */
public class Task 
{
    private int 	  taskId;
    private String    title;
    private String    description;
    private String    status;

    public Task(String title, String description, String status) {
        this.title = title;
        this.description = description;
        this.status = status;
    }
    
    public Task(int taskId, String title, String description, String status) {
        this.taskId = taskId;
        this.title = title;
        this.description = description;
        this.status = status;
    }

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getTaskId() {
		return taskId;
	}

	@Override
	public int hashCode() {
		return Objects.hash(description, status, taskId, title);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Task other = (Task) obj;
		return Objects.equals(description, other.description) && Objects.equals(status, other.status)
				&& taskId == other.taskId && Objects.equals(title, other.title);
	}

	@Override
	public String toString() {
		return "Task [taskId=" + taskId + ", title=" + title + ", description=" + description + ", status=" + status
				+ "]";
	}

	


}