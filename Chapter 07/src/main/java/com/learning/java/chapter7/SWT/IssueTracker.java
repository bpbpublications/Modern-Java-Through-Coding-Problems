/**
 * Chapter 7: Build and Test CRUD Applications CLI to GUI - Issue tracker with SWT
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:  A desktop-based Issue Tracking application implemented using the Eclipse SWT framework.
 * This class provides a graphical user interface for performing CRUD (Create, Read, Update, Delete) operations on
 * issues, including support for severity classification, searching, and real-time table updates.
 */
package com.learning.java.chapter7.SWT;

import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Combo;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.MessageBox;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Table;
import org.eclipse.swt.widgets.TableColumn;
import org.eclipse.swt.widgets.TableItem;
import org.eclipse.swt.widgets.Text;

public final class IssueTracker {

    private final IssueRepository repo;

    private Display display;
    private Shell   shell;
    private Table 	table;
    private Text 	titleText;
    private Text 	descText;
    private Combo 	severityCombo; 
    private Text 	searchText;
    private Integer selectedId = null;

    private static final DateTimeFormatter CREATED_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final String[] SEVERITY_LEVELS = {"Critical", "High", "Medium", "Low"};

    public IssueTracker() {
        this.repo = new IssueRepository();
    }

    public void open() 
    {
        display = new Display();
        shell = new Shell(display);
        shell.setText("SWT Issue Tracker");
        shell.setSize(900, 650);
        shell.setLayout(new GridLayout(2, false));

        Composite searchComp = new Composite(shell, SWT.NONE);
        searchComp.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 2, 1));
        searchComp.setLayout(new GridLayout(3, false));
        new Label(searchComp, SWT.NONE).setText("Search:");
        searchText = new Text(searchComp, SWT.BORDER | SWT.SEARCH | SWT.ICON_SEARCH);
        searchText.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));
        Button searchButton = new Button(searchComp, SWT.PUSH);
        searchButton.setText("Go");
        searchButton.addListener(SWT.Selection, e -> loadIssues(safeTrim(searchText.getText())));

        // Title
        new Label(shell, SWT.NONE).setText("Title:");
        titleText = new Text(shell, SWT.BORDER);
        titleText.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));

        // Severity Combo Box
        new Label(shell, SWT.NONE).setText("Severity:");
        severityCombo = new Combo(shell, SWT.DROP_DOWN | SWT.READ_ONLY);
        severityCombo.setItems(SEVERITY_LEVELS);
        severityCombo.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));
        severityCombo.select(2);  // Default to "Medium"

        // Description
        new Label(shell, SWT.NONE).setText("Description:");
        descText = new Text(shell, SWT.BORDER | SWT.MULTI | SWT.WRAP | SWT.V_SCROLL);
        GridData descData = new GridData(SWT.FILL, SWT.FILL, true, true, 2, 1);
        descData.heightHint = 120;
        descText.setLayoutData(descData);

        // Buttons
        Composite btnComp = new Composite(shell, SWT.NONE);
        btnComp.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 2, 1));
        btnComp.setLayout(new GridLayout(4, true));
        
        Button addButton = new Button(btnComp, SWT.PUSH);
        addButton.setText("Add");
        
        Button updateButton = new Button(btnComp, SWT.PUSH);
        updateButton.setText("Update");
        Button deleteButton = new Button(btnComp, SWT.PUSH);
        deleteButton.setText("Delete");
        Button clearButton = new Button(btnComp, SWT.PUSH);
        clearButton.setText("Clear");

        // Table
        table = new Table(shell, SWT.BORDER | SWT.FULL_SELECTION | SWT.V_SCROLL | SWT.H_SCROLL);
        table.setHeaderVisible(true);
        table.setLinesVisible(true);
        table.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true, 2, 1));

        TableColumn colId = new TableColumn(table, SWT.NONE);
        colId.setText("ID");
        colId.setWidth(60);

        TableColumn colTitle = new TableColumn(table, SWT.NONE);
        colTitle.setText("Title");
        colTitle.setWidth(200);

        TableColumn colSeverity = new TableColumn(table, SWT.NONE);
        colSeverity.setText("Severity");
        colSeverity.setWidth(100);

        TableColumn colDesc = new TableColumn(table, SWT.NONE);
        colDesc.setText("Description");
        colDesc.setWidth(300);

        TableColumn colCreated = new TableColumn(table, SWT.NONE);
        colCreated.setText("Created At");
        colCreated.setWidth(160);

        // Listeners for CRUD operations with severity
        
        addButton.addListener(SWT.Selection, e -> {
            String title = safeTrim(titleText.getText());
            if (title.isEmpty()) {
                showMessage("Title is required.");
                return;
            }
            String desc = safeTrim(descText.getText());
            String severity = severityCombo.getText();
            try {
                repo.addIssue(new Issue(title, desc, severity));
                clearInputs();
                loadIssues(null);
            } catch (SQLException ex) {
                showMessage("Add failed: " + ex.getMessage());
            }
        });

        updateButton.addListener(SWT.Selection, e -> {
            if (selectedId == null) {
                showMessage("Select an issue to update (double-click a row).");
                return;
            }
            String title = safeTrim(titleText.getText());
            if (title.isEmpty()) {
                showMessage("Title is required.");
                return;
            }
            String desc = safeTrim(descText.getText());
            String severity = severityCombo.getText();
            try {
                repo.updateIssue(new Issue(selectedId, title, desc, severity, null));
                clearInputs();
                loadIssues(null);
            } catch (SQLException ex) {
                showMessage("Update failed: " + ex.getMessage());
            }
        });

        deleteButton.addListener(SWT.Selection, e -> {
            TableItem[] sel = table.getSelection();
            if (sel.length == 0) {
                showMessage("Select an issue to delete.");
                return;
            }
            int id = Integer.parseInt(sel[0].getText(0));
            if (confirm("Delete issue id=" + id + "?")) {
                try {
                    repo.deleteIssue(id);
                    clearInputs();
                    loadIssues(null);
                } catch (SQLException ex) {
                    showMessage("Delete failed: " + ex.getMessage());
                }
            }
        });

        clearButton.addListener(SWT.Selection, e -> {
            clearInputs();
            table.deselectAll();
        });

        table.addListener(SWT.MouseDoubleClick, e -> {
            TableItem[] sel = table.getSelection();
            if (sel.length == 0) return;
            selectedId = Integer.valueOf(sel[0].getText(0));
            titleText.setText(sel[0].getText(1));
            severityCombo.setText(sel[0].getText(2));
            descText.setText(sel[0].getText(3));
        });

        // Close DB on dispose
        shell.addListener(SWT.Dispose, e -> repo.close());

        // Initial load
        loadIssues(null);

        shell.open();
        while (!shell.isDisposed()) {
            if (!display.readAndDispatch()) display.sleep();
        }
        display.dispose();
    }

    private void loadIssues(String query) {
        table.removeAll();
        try {
            List<Issue> issues = repo.listIssues(query);
            for (Issue is : issues) {
                TableItem it = new TableItem(table, SWT.NONE);
                it.setText(0, String.valueOf(is.getId()));
                it.setText(1, safe(is.getTitle()));
                it.setText(2, safe(is.getSeverity()));
                it.setText(3, safe(is.getDescription()));
                it.setText(4, is.getCreatedAt() == null ? "" : CREATED_FMT.format(is.getCreatedAt()));
            }
        } catch (SQLException e) {
            showMessage("Load failed: " + e.getMessage());
        }
    }

    private boolean confirm(String msg) {
        MessageBox mb = new MessageBox(shell, SWT.ICON_QUESTION | SWT.YES | SWT.NO);
        mb.setMessage(msg);
        return mb.open() == SWT.YES;
    }

    private void showMessage(String msg) {
        MessageBox mb = new MessageBox(shell, SWT.ICON_INFORMATION | SWT.OK);
        mb.setMessage(msg);
        mb.open();
    }

    private void clearInputs() {
        selectedId = null;
        if (titleText != null && !titleText.isDisposed()) titleText.setText("");
        if (descText != null && !descText.isDisposed()) descText.setText("");
        if (severityCombo != null && !severityCombo.isDisposed()) severityCombo.select(2); // reset to Medium
    }

    private static String safeTrim(String s) {
        return s == null ? "" : s.trim();
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }

    public static void main(String[] args) {
        new IssueTracker().open();
    }
}
