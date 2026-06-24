/**
 * Chapter 7: Build and Test CRUD Applications CLI to GUI - Attendance tracker with Swing components
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description: JUnit 5 test class for validating the core behavior of the EmployeeAttendanceTracker
 * Swing application. This class focuses on verifying attendance record creation logic,
 * including successful record addition and validation failure when mandatory input is missing.
 * 
 * Reflection is intentionally used to access private UI components and invoke internal methods, allowing unit	
 * testing of GUI-driven logic without manual interaction.
 * 
 */
package com.learning.java.chapter7.Swing;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.awt.event.ActionEvent;
import java.time.LocalDate;

import javax.swing.JComboBox;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class EmployeeAttendanceTrackerTest {

    private EmployeeAttendanceTracker tracker;
    private JTextField nameField;
    private JComboBox<String> statusBox;
    private DefaultTableModel tableModel;

    @BeforeEach
    public void setup() {
        tracker = new EmployeeAttendanceTracker();
        // Access private fields via reflection
        nameField = getTextField("nameField");
        statusBox = getComboBox("statusBox");
        tableModel = getTableModel();
    }

    @Test
    public void testAddRecordWithValidName() throws Exception {
        nameField.setText("Ashvika Agarwal");
        statusBox.setSelectedItem("Present");

        // Using reflection here to invoke private method for testing (since it’s core logic)
        java.lang.reflect.Method addRecordMethod =
                EmployeeAttendanceTracker.class.getDeclaredMethod("addRecord", ActionEvent.class);
        addRecordMethod.setAccessible(true);
        addRecordMethod.invoke(tracker, new ActionEvent(this, ActionEvent.ACTION_PERFORMED, null));

        assertEquals(1, tableModel.getRowCount());
        assertEquals("Ashvika Agarwal", tableModel.getValueAt(0, 1));
        assertEquals("Present", tableModel.getValueAt(0, 2));
        assertEquals(LocalDate.now(), tableModel.getValueAt(0, 3));
    }

    @Test
    public void testAddRecordWithEmptyNameDoesNotAdd() throws Exception {
        int initialRowCount = tableModel.getRowCount();

        nameField.setText("");
        statusBox.setSelectedItem("Absent");

        java.lang.reflect.Method addRecordMethod =
                EmployeeAttendanceTracker.class.getDeclaredMethod("addRecord", ActionEvent.class);
        addRecordMethod.setAccessible(true);
        addRecordMethod.invoke(tracker, new ActionEvent(this, ActionEvent.ACTION_PERFORMED, null));

        // Since name is empty, no new row should be added
        assertEquals(initialRowCount, tableModel.getRowCount());
    }

    @Test
    public void testIdAutoIncrementForMultipleRecords() throws Exception {
        // First record
        nameField.setText("Employee One");
        statusBox.setSelectedItem("Present");

        java.lang.reflect.Method addRecordMethod =
                EmployeeAttendanceTracker.class.getDeclaredMethod("addRecord", ActionEvent.class);
        addRecordMethod.setAccessible(true);
        addRecordMethod.invoke(tracker, new ActionEvent(this, ActionEvent.ACTION_PERFORMED, null));

        // Second record
        nameField.setText("Employee Two");
        statusBox.setSelectedItem("Absent");
        addRecordMethod.invoke(tracker, new ActionEvent(this, ActionEvent.ACTION_PERFORMED, null));

        // Assertions
        assertEquals(2, tableModel.getRowCount());
        assertEquals(1, tableModel.getValueAt(0, 0)); // First ID
        assertEquals(2, tableModel.getValueAt(1, 0)); // Second ID
    }
    
    
    // Helper methods to access private fields
    private JTextField getTextField(String fieldName) {
        try {
            var field = EmployeeAttendanceTracker.class.getDeclaredField(fieldName);
            field.setAccessible(true);
            return (JTextField) field.get(tracker);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private JComboBox<String> getComboBox(String fieldName) {
        try {
            var field = EmployeeAttendanceTracker.class.getDeclaredField(fieldName);
            field.setAccessible(true);
            return (JComboBox<String>) field.get(tracker);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private DefaultTableModel getTableModel() {
        try {
            var field = EmployeeAttendanceTracker.class.getDeclaredField("tableModel");
            field.setAccessible(true);
            return (DefaultTableModel) field.get(tracker);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
