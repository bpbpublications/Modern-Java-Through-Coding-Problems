package com.learning.java.chapter7.JavaFX;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
/**
 * Chapter 7: Build and Test CRUD Applications CLI to GUI - Personal Tracker using JavaFX
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description: A JavaFX-based Personal Task Manager application that demonstrates CRUD (Create, Read, Update, Delete)
 * operations using a graphical user interface. Users can add, update, and delete tasks, each
 * consisting of a title, description, and status, displayed in a tabular format.
 * 
 * This design will follow a layered design by creating three classes, Task, TaskDAO, and TaskManager
 * 
 */
public class TaskManagerApp extends Application 
{
    private TableView<Task>  table 		= new TableView<>();
    private TaskDAO 	     taskDao    = new TaskDAO();
    private TextField 		 descField  = new TextField();
    private TextField 		 titleField = new TextField();
    private ComboBox<String> statusBox  = new ComboBox<>();
    
    public static void main(String[] args) 
    {
        launch(); // Call launch method of Application
    }

    @Override
    public void start(Stage stage) 
    {
        ObservableList<Task> data = FXCollections.observableArrayList(taskDao.getAllTasks());
     
        TableColumn<Task, String> taskIdCol = new TableColumn<>("Task ID");
        taskIdCol.setCellValueFactory(cell -> new SimpleStringProperty(String.valueOf(cell.getValue().getTaskId())));
        
        TableColumn<Task, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(cell -> new SimpleStringProperty(String.valueOf(cell.getValue().getTitle())));

        TableColumn<Task, String> descCol = new TableColumn<>("Description");
        descCol.setCellValueFactory(cell -> new SimpleStringProperty(String.valueOf(cell.getValue().getDescription())));
        
        TableColumn<Task, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getStatus()));

        table.setItems(data);
        table.getColumns().addAll(taskIdCol, titleCol, descCol, statusCol);
       
        titleField.setPromptText("Title");
        descField.setPromptText("Description");
        
        statusBox.setItems(FXCollections.observableArrayList("ToDo", "Started", "Completed", "On-Hold"));
        statusBox.setPromptText("Status");

        Button addTaskButton = new Button("Add");
        addTaskButton.setOnAction(e -> {
            try {
				String title = titleField.getText();
				String desc = descField.getText();
				String status = statusBox.getValue();
				if (!title.isEmpty()) 
				{
				    Task task = new Task(title, desc, status);
				    taskDao.addTask(task);
				    data.setAll(taskDao.getAllTasks());
				    titleField.clear();
				    descField.clear();
				}
				else 
				{
				    showAlert("No value entered", "Title can't be empty");
				}
			} catch (RuntimeException ex) {
				showAlert("Database Error", "Failed to add task: " + ex.getMessage());
			}
        });

        Button deleteTaskButton = new Button("Delete");
        deleteTaskButton.setOnAction(e -> {
            try {
				Task selected = table.getSelectionModel().getSelectedItem();
				if (selected != null) {
				    taskDao.deleteTask(selected);
				    data.setAll(taskDao.getAllTasks());
				}
				else 
				{
				    showAlert("No task selected", "Please select a task to delete.");
				}
			} catch (RuntimeException ex) {
				showAlert("Database Error", "Failed to Delete task: " + ex.getMessage());
			}
        });
        
        Button updateTaskButton = new Button("Update");
        updateTaskButton.setOnAction(e -> 
        {
            try {
				Task selectedTask = table.getSelectionModel().getSelectedItem();
				if (selectedTask != null) 
				{
				    String updatedTitle = titleField.getText();
				    String updatedDesc = descField.getText();
				    String status 	   = statusBox.getValue();
				    if (!updatedTitle.isBlank()) 
				    {
				        selectedTask.setTitle(updatedTitle);
				        selectedTask.setDescription(updatedDesc);
				        selectedTask.setStatus(status);
				        taskDao.updateTask(selectedTask);
				        table.refresh(); // Refresh the table to reflect changes
				        titleField.clear();
				        descField.clear();
				        table.getSelectionModel().clearSelection();
				    }
				}
				else 
				{
				    showAlert("No task selected", "Please select a task to update.");
				}
			} catch (RuntimeException ex) {
				showAlert("Database Error", "Failed to Update task: " + ex.getMessage());
			}
        });

        table.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                titleField.setText(newSelection.getTitle());
                descField.setText(newSelection.getDescription());
                statusBox.setValue(newSelection.getStatus());
            }
        });

        // First row: Fields
        HBox fieldRow = new HBox(10, titleField, descField, statusBox);
        fieldRow.setPadding(new Insets(10));
        
        // Second row: Buttons
        HBox buttonRow = new HBox(10, addTaskButton, deleteTaskButton, updateTaskButton);
        buttonRow.setPadding(new Insets(10));

        // Combine into main form layout
        VBox form = new VBox(10, fieldRow, buttonRow);
        
        VBox root = new VBox(10, table, form);
        root.setPadding(new Insets(10));
        stage.setScene(new Scene(root, 400, 400));
        stage.setTitle("Personal Task Manager @JavaFX");
        stage.show();
    }

    private void showAlert(String title, String message) 
    {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}