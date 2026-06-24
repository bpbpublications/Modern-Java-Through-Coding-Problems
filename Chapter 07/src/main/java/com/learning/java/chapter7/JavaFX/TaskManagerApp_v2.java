package com.learning.java.chapter7.JavaFX;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
/**
 * Chapter 7: Build and Test CRUD Applications CLI to GUI - Enhanced personal Tracker using JavaFX
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description: Enhanced version to add the ability to sort tasks by any field, perform searches on key attributes,
 * and export the task list for local storage, making it more practical for everyday use.
 * 
 */
public class TaskManagerApp_v2 extends Application 
{
    private TableView<Task>  table = new TableView<>();
    private TaskDAO 	     taskDao = new TaskDAO();
    private TextField 		 descField = new TextField();
    private TextField 		 titleField = new TextField();
    private ComboBox<String> statusBox = new ComboBox<>();
    
    public static void main(String[] args) 
    {
        launch(); // Call launch method of Application
    }

    @Override
    public void start(Stage stage) 
    {
        ObservableList<Task> data = FXCollections.observableArrayList(taskDao.getAllTasks());
        
        // FilteredList for searching
        FilteredList<Task> filteredData = new FilteredList<>(data, p -> true);

        // Search field
        TextField searchField = new TextField();
        searchField.setPromptText("Search by Title or Description...");
        searchField.textProperty().addListener((obs, oldVal, newVal) -> {
            String filter = newVal == null ? "" : newVal.toLowerCase();
            filteredData.setPredicate(task -> {
                if (filter.isEmpty()) {
                    return true;
                }
                return task.getTitle().toLowerCase().contains(filter) ||
                       task.getDescription().toLowerCase().contains(filter);
            });
        });

        
        TableColumn<Task, String> taskIdCol = new TableColumn<>("Task ID");
        taskIdCol.setCellValueFactory(cell -> new SimpleStringProperty(String.valueOf(cell.getValue().getTaskId())));
        
        TableColumn<Task, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(cell -> new SimpleStringProperty(String.valueOf(cell.getValue().getTitle())));

        TableColumn<Task, String> descCol = new TableColumn<>("Description");
        descCol.setCellValueFactory(cell -> new SimpleStringProperty(String.valueOf(cell.getValue().getDescription())));
        
        TableColumn<Task, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getStatus()));


        table.setItems(data);
        
       // Row highlighting based on Status
        table.setRowFactory(tv -> new TableRow<Task>() {
            @Override
            protected void updateItem(Task task, boolean empty) {
                super.updateItem(task, empty);
                if (empty || task == null || task.getStatus() == null) {
                    setStyle("");
                } else {
                    switch (task.getStatus()) {
                        case "Completed":
                            setStyle("-fx-background-color: lightgreen;");
                            break;
                        case "On-Hold":
                            setStyle("-fx-background-color: khaki;");
                            break;
                        case "Started":
                            setStyle("-fx-background-color: lightblue;");
                            break;
                        case "ToDo":
                            setStyle("-fx-background-color: lightcoral;");
                            break;
                        default:
                            setStyle("");
                            break;
                    }
                }
            }
        });

        
        table.getColumns().addAll(taskIdCol, titleCol, descCol, statusCol);
        
        SortedList<Task> sortedData = new SortedList<>(filteredData);
        sortedData.comparatorProperty().bind(table.comparatorProperty());
        table.setItems(sortedData);

        
        titleField.setPromptText("Title");
        descField.setPromptText("Description");
        
        statusBox.setItems(FXCollections.observableArrayList("ToDo", "Started", "Completed", "On-Hold"));
        statusBox.setPromptText("Status");

        Button addTaskButton = new Button("Add");
        addTaskButton.setOnAction(e -> {
            try {
				String title  = titleField.getText();
				String desc   = descField.getText();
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
        
        Button exportCsvButton = new Button("Export to CSV");
        exportCsvButton.setOnAction(e -> exportTasksToCSV());

        // First row: Fields
        HBox fieldRow = new HBox(10, titleField, descField, statusBox);
        fieldRow.setPadding(new Insets(10));
        
        // Second row: Buttons
        HBox buttonRow = new HBox(10, addTaskButton, deleteTaskButton, updateTaskButton, exportCsvButton);
        buttonRow.setPadding(new Insets(10));

        // Combine into main form layout
        VBox form = new VBox(10, fieldRow, buttonRow);
        
        VBox root = new VBox(10, searchField, table, form);
        root.setPadding(new Insets(10));
        stage.setScene(new Scene(root, 400, 400));
        stage.setTitle("Personal Task Manager - V2 @JavaFX");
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
    
    private void exportTasksToCSV() 
    {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Tasks as CSV");
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("CSV Files", "*.csv")
        );
        File file = fileChooser.showSaveDialog(table.getScene().getWindow());
        if (file != null) {
            try (PrintWriter writer = new PrintWriter(file)) {
                // Header row
                writer.println("ID,Title,Description,Status");

                // Data rows
                for (Task task : taskDao.getAllTasks()) {
                    writer.printf("%s,%s,%s,%s%n",
                            task.getTaskId(),
                            escapeCsv(task.getTitle()),
                            escapeCsv(task.getDescription()),
                            task.getStatus());
                }
                showAlert(Alert.AlertType.INFORMATION, "Export Successful", "Tasks exported to " + file.getAbsolutePath());
            } catch (IOException ex) {
                showAlert(Alert.AlertType.ERROR, "Export Failed", "Could not save file: " + ex.getMessage());
            }
        }
    }

    // Escape CSV special characters
    private String escapeCsv(String value) {
        if (value == null) return "";
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            value = value.replace("\"", "\"\"");
            return "\"" + value + "\"";
        }
        return value;
    }

    // Reusable alert method
    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    
}