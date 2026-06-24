/**
 * Chapter 7: Build and Test CRUD Applications CLI to GUI - Interactive Java CRUD CLI application
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description: 
 * A simple command-line interface (CLI) application for tracking tasks.
 * This class provides a text-based menu that allows users to:
 * <ul>
 *     <li>Add new tasks with a title, description, and status</li>
 *     <li>List all tasks currently stored in memory</li>
 *     <li>Exit the application</li>
 * </ul>
 * Tasks are stored in an in-memory list and assigned auto-incremented IDs.
 * This CLI version complements the JavaFX-based Task tracker by reusing
 * the same {@link Task} model for consistency across interfaces.
 * </p>
 *
 * <p><strong>Note:</strong> Since data is stored only in memory, all tasks
 * will be lost once the program exits.</p>
 */
package com.learning.java.chapter7.CLI;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import com.learning.java.chapter7.JavaFX.Task;

public class TaskTrackerCLI {

    private static List<Task> taskList = new ArrayList<>();
    private static int taskIdCounter = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n**** Task Tracker Menu ****");
            System.out.println("1. Add Task");
            System.out.println("2. List Tasks");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addTask(scanner);
                    break;

                case "2":
                    listTasks();
                    break;

                case "3":
                    exit = true;
                    System.out.println("Exiting Task Manager....");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private static void addTask(Scanner scanner) 
    {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine();

        System.out.print("Enter task description: ");
        String description = scanner.nextLine();

        System.out.print("Enter task status (ToDo/InProgress/Done): ");
        String status = scanner.nextLine();
        if ("".equals(status)) {
            status = "ToDo"; // Default status
        }

        Task newTask = new Task(taskIdCounter++, title, description, status);
        taskList.add(newTask);
        System.out.println("Task added: " + newTask);
    }

    private static void listTasks() {
        if (taskList.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        System.out.println("Current Tasks:");
        for (Task task : taskList) {
            System.out.println(task);
        }
    }
}

