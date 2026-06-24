
package com.learning.java.chapter7.Swing;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
/**
 * Chapter 7: Build and Test CRUD Applications CLI to GUI - Attendance tracker with Swing components
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:A Swing-based GUI application that demonstrates a simple in-memory Employee
 * Attendance Tracker. It allows users to add attendance records containing employee name,
 * attendance status, and date, and display them in a tabular format.
 * 
 * The application also supports exporting attendance data to a CSV file, making it suitable
 * for illustrating basic CRUD operations, event handling, and file I/O using Java 17 and Swing framework.
 */
public class EmployeeAttendanceTracker extends JFrame {

	private static final long serialVersionUID = 1L;
    private DefaultTableModel tableModel;
    private JTextField nameField;
    private JComboBox<String> statusBox;
    private int idCounter = 1;

    public EmployeeAttendanceTracker() {
        setTitle("Employee Attendance Tracker @Java-Swing");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Top panel (Form)
        JPanel formPanel = new JPanel(new FlowLayout());
        nameField = new JTextField(15);
        statusBox = new JComboBox<>(new String[]{"Present", "Absent", "On Leave"});
        JButton addButton = new JButton("Add Record");
        JButton exportButton = new JButton("Export CSV");

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Status:"));
        formPanel.add(statusBox);
        formPanel.add(addButton);
        formPanel.add(exportButton);

        // Table
        tableModel = new DefaultTableModel(new Object[]{"ID", "Name", "Status", "Date"}, 0);
        JTable table = new JTable(tableModel);
        
     // Center-align ID, Status, Date columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centerRenderer); // ID
        table.getColumnModel().getColumn(1).setCellRenderer(centerRenderer); // Name	
        table.getColumnModel().getColumn(2).setCellRenderer(centerRenderer); // Status
        table.getColumnModel().getColumn(3).setCellRenderer(centerRenderer); // Date
        
        JScrollPane tableScrollPane = new JScrollPane(table);

        // Add listeners
        addButton.addActionListener(this::addRecord);
        exportButton.addActionListener(e -> exportToCSV());

        // Layout
        add(formPanel, BorderLayout.NORTH);
        add(tableScrollPane, BorderLayout.CENTER);
    }

    protected void addRecord(ActionEvent e) {
        String name = nameField.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a name!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String status = (String) statusBox.getSelectedItem();
        LocalDate today = LocalDate.now();

        tableModel.addRow(new Object[]{idCounter++, name, status, today});
        nameField.setText("");
    }

    private void exportToCSV() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save CSV");
        int userSelection = fileChooser.showSaveDialog(this);
        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File fileToSave = fileChooser.getSelectedFile();
            try (FileWriter writer = new FileWriter(fileToSave)) {
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    for (int j = 0; j < tableModel.getColumnCount(); j++) {
                        writer.write(tableModel.getValueAt(i, j).toString());
                        if (j < tableModel.getColumnCount() - 1) {
                            writer.write(",");
                        }
                    }
                    writer.write("\n");
                }
                JOptionPane.showMessageDialog(this, "Data exported successfully!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error saving file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EmployeeAttendanceTracker().setVisible(true));
    }
}

