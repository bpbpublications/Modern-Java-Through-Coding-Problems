package com.learning.java.chapter7.JavaFX;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Chapter 7: Build and Test CRUD Applications CLI to GUI - Personal Tracker using JavaFX
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description: Data Access Object for Task entity with proper exception handling
 */
public class TaskDAO {
    private static final String DB_URL = "jdbc:sqlite:TaskTracker.db";

    public TaskDAO() 
    {
    	try 
    	{
            initializeDatabase();
        } 
    	catch (SQLException e) {
            throw new RuntimeException("Fatal Error: Could not initialize database", e);
        }
    }
    
    private void initializeDatabase() throws SQLException {
    	String sql = "CREATE TABLE IF NOT EXISTS tasks ("
  			   + "taskId INTEGER PRIMARY KEY AUTOINCREMENT,"
  			   + "title TEXT, "
  			   + "description TEXT,"
  			   + "status TEXT DEFAULT 'ToDo')";
     	
         try (Connection conn = DriverManager.getConnection(DB_URL);
              Statement stmt = conn.createStatement()) 
         {
         	System.out.println("SQL Execution: "+ sql);
            stmt.executeUpdate(sql);
         } 
    }
    /*
     * Retrieves all tasks from the database
     */
    public List<Task> getAllTasks () 
    {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT * FROM tasks";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) 
        {
            while (rs.next()) 
            {
                tasks.add(new Task(rs.getInt("taskId"),
                				   rs.getString("title"), 
                				   rs.getString("description"), 
                				   rs.getString("status")));
            }
        } catch (SQLException e) {
        	throw new RuntimeException("Failed to retrieve tasks from database", e);
        }
        return tasks;
    }
    /*
     * Inserting new task in Tasks table. TaskId will be automatically inserted
     */
    public void addTask(Task task) 
    {
        if (task == null || task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Task and title cannot be null or empty");
        }
        String insertSQL = "INSERT INTO tasks(title, description, status) VALUES (?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(insertSQL)) 
        {
        	if ("".equals(task.getStatus())) task.setStatus("ToDo");
        	
            pstmt.setString(1, task.getTitle());
            pstmt.setString(2, task.getDescription());
            pstmt.setString(3, task.getStatus());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
            	System.out.println("Task added successfully: " + task.getTitle());
            } else {
                throw new SQLException("Adding task failed, no rows affected");
            }
        } catch (SQLException e) {
        	throw new RuntimeException("Failed to add task: " + e.getMessage(), e);
        }
    }
    /*
     * Deleting selecting task based on TaskId from Tasks Table
     */
    public void deleteTask(Task task) 
    {
        if (task == null || task.getTaskId() <= 0) {
            throw new IllegalArgumentException("Invalid task for deletion");
        }
        String deleteSQL = "DELETE FROM tasks WHERE taskId = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(deleteSQL)) {
            pstmt.setInt(1, task.getTaskId());
            int rowsAffected =pstmt.executeUpdate();
            if (rowsAffected > 0) {
            	System.out.println("Task deleted successfully - ID: " + task.getTaskId());
            } else {
            	System.out.println("No task found with ID: " + task.getTaskId());
                throw new SQLException("Task not found for deletion");
            }
        } catch (SQLException e) {
        	 throw new RuntimeException("Failed to delete task: " + e.getMessage(), e);
        }
    }
    
    public void updateTask(Task task) {
    	// Validation of input task data
        if (task == null || task.getTaskId() <= 0) {
            throw new IllegalArgumentException("Invalid task for update");
        }
        
        if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Task title cannot be null or empty");
        }
        String updateSQL = "UPDATE tasks SET title = ?, description = ?, status =? WHERE taskId = ?";
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(updateSQL)) {
            pstmt.setString(1, task.getTitle());
            pstmt.setString(2, task.getDescription());
            pstmt.setString(3, task.getStatus());
            pstmt.setInt(4, task.getTaskId());
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Task updated successfully - ID: " + task.getTaskId());
            } else {
            	System.out.println("No task found with ID: " + task.getTaskId());
                throw new SQLException("Task not found for update");
            }
        } catch (SQLException e) {
        	 throw new RuntimeException("Failed to update task: " + e.getMessage(), e);
        }
    }
    
}