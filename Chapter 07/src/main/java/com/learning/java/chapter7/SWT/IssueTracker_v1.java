/**
 * Chapter 7: Build and Test CRUD Applications CLI to GUI - Issue tracker with SWT
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 */
package com.learning.java.chapter7.SWT;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.MessageBox;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Table;
import org.eclipse.swt.widgets.TableColumn;
import org.eclipse.swt.widgets.TableItem;
import org.eclipse.swt.widgets.Text;

public class IssueTracker_v1 {

    private static final String DB_URL = "jdbc:sqlite:IssueTracker.db";

    private Connection connection;
    private Display display;
    private Shell shell;
    private Table table;
    private Text titleText;
    private Text descText;
    private Text searchText;
    private Integer selectedId = null;

    public IssueTracker_v1() {
        initDb();
    }

    private void initDb() {
        try {
            connection = DriverManager.getConnection(DB_URL);
            try (Statement stmt = connection.createStatement()) {
                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS issues ("
                        + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                        + "title TEXT NOT NULL, "
                        + "description TEXT, "
                        + "created_at TEXT DEFAULT CURRENT_TIMESTAMP)"
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void open() {
        display = new Display();
        shell = new Shell(display);
        shell.setText("SWT Issue Tracker");
        shell.setSize(900, 600);
        shell.setLayout(new GridLayout(2, false));

        // --- Search bar ---
        Composite searchComp = new Composite(shell, SWT.NONE);
        searchComp.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 2, 1));
        searchComp.setLayout(new GridLayout(3, false));

        new Label(searchComp, SWT.NONE).setText("Search:");
        searchText = new Text(searchComp, SWT.BORDER | SWT.SEARCH | SWT.ICON_SEARCH);
        searchText.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));
        Button searchBtn = new Button(searchComp, SWT.PUSH);
        searchBtn.setText("Go");
        searchBtn.addListener(SWT.Selection, e -> loadIssues(searchText.getText().trim()));

        // --- Title ---
        new Label(shell, SWT.NONE).setText("Title:");
        titleText = new Text(shell, SWT.BORDER);
        titleText.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));

        // --- Description ---
        new Label(shell, SWT.NONE).setText("Description:");
        descText = new Text(shell, SWT.BORDER | SWT.MULTI | SWT.WRAP | SWT.V_SCROLL);
        GridData descData = new GridData(SWT.FILL, SWT.FILL, true, true);
        descData.heightHint = 120;
        descText.setLayoutData(descData);

        // --- Buttons ---
        Composite btnComp = new Composite(shell, SWT.NONE);
        btnComp.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false, 2, 1));
        btnComp.setLayout(new GridLayout(4, true));

        Button addBtn = new Button(btnComp, SWT.PUSH);
        addBtn.setText("Add");

        Button updateBtn = new Button(btnComp, SWT.PUSH);
        updateBtn.setText("Update");

        Button deleteBtn = new Button(btnComp, SWT.PUSH);
        deleteBtn.setText("Delete");

        Button clearBtn = new Button(btnComp, SWT.PUSH);
        clearBtn.setText("Clear");

        // --- Table ---
        table = new Table(shell, SWT.BORDER | SWT.FULL_SELECTION | SWT.V_SCROLL | SWT.H_SCROLL);
        table.setHeaderVisible(true);
        table.setLinesVisible(true);
        GridData tableData = new GridData(SWT.FILL, SWT.FILL, true, true, 2, 1);
        table.setLayoutData(tableData);

        TableColumn colId = new TableColumn(table, SWT.NONE);
        colId.setText("ID");
        colId.setWidth(60);

        TableColumn colTitle = new TableColumn(table, SWT.NONE);
        colTitle.setText("Title");
        colTitle.setWidth(260);

        TableColumn colDesc = new TableColumn(table, SWT.NONE);
        colDesc.setText("Description");
        colDesc.setWidth(420);

        TableColumn colCreated = new TableColumn(table, SWT.NONE);
        colCreated.setText("Created At");
        colCreated.setWidth(160);

        // --- Listeners (CRUD) ---
        addBtn.addListener(SWT.Selection, e -> {
            String title = titleText.getText().trim();
            String desc = descText.getText().trim();
            if (title.isEmpty()) {
                showMessage("Title is required.");
                return;
            }
            addIssue(title, desc);
            clearInputs();
            loadIssues(null);
        });

        updateBtn.addListener(SWT.Selection, e -> {
            if (selectedId == null) {
                showMessage("Select an issue to update (double-click a row).");
                return;
            }
            String title = titleText.getText().trim();
            if (title.isEmpty()) {
                showMessage("Title is required.");
                return;
            }
            updateIssue(selectedId, title, descText.getText().trim());
            clearInputs();
            loadIssues(null);
        });

        deleteBtn.addListener(SWT.Selection, e -> {
            TableItem[] sel = table.getSelection();
            if (sel.length == 0) {
                showMessage("Select an issue to delete.");
                return;
            }
            int id = Integer.parseInt(sel[0].getText(0));
            boolean ok = confirm("Delete issue id=" + id + "?");
            if (ok) {
                deleteIssue(id);
                clearInputs();
                loadIssues(null);
            }
        });

        clearBtn.addListener(SWT.Selection, e -> {
            clearInputs();
            table.deselectAll();
        });

        table.addListener(SWT.MouseDoubleClick, e -> {
            TableItem[] sel = table.getSelection();
            if (sel.length == 0) return;
            selectedId = Integer.valueOf(sel[0].getText(0));
            titleText.setText(sel[0].getText(1));
            descText.setText(sel[0].getText(2));
        });

        // Ensure DB is closed when shell is disposed
        shell.addListener(SWT.Dispose, e -> {
            try {
                if (connection != null && !connection.isClosed()) connection.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        });

        // Initial load
        loadIssues(null);

        shell.open();
        while (!shell.isDisposed()) {
            if (!display.readAndDispatch()) display.sleep();
        }
        display.dispose();
    }

    // --- CRUD operations ---
    private void addIssue(String title, String description) {
        String sql = "INSERT INTO issues (title, description) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, title);
            ps.setString(2, description);
            ps.executeUpdate();
        } catch (SQLException e) {
            showMessage("Add failed: " + e.getMessage());
        }
    }

    private void updateIssue(int id, String title, String description) {
        String sql = "UPDATE issues SET title = ?, description = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, title);
            ps.setString(2, description);
            ps.setInt(3, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            showMessage("Update failed: " + e.getMessage());
        }
    }

    private void deleteIssue(int id) {
        String sql = "DELETE FROM issues WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            showMessage("Delete failed: " + e.getMessage());
        }
    }

    private void loadIssues(String query) {
        table.removeAll();
        String sql = "SELECT id, title, description, created_at FROM issues";
        boolean useQuery = query != null && !query.isEmpty();
        if (useQuery) sql += " WHERE title LIKE ? OR description LIKE ?";
        sql += " ORDER BY id DESC";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            if (useQuery) {
                String q = "%" + query + "%";
                ps.setString(1, q);
                ps.setString(2, q);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    TableItem it = new TableItem(table, SWT.NONE);
                    it.setText(new String[]{
                            String.valueOf(rs.getInt("id")),
                            safe(rs.getString("title")),
                            safe(rs.getString("description")),
                            safe(rs.getString("created_at"))
                    });
                }
            }
        } catch (SQLException e) {
            showMessage("Load failed: " + e.getMessage());
        }
    }

    private String safe(String s) { return s == null ? "" : s; }

    private void clearInputs() {
        selectedId = null;
        if (titleText != null && !titleText.isDisposed()) titleText.setText("");
        if (descText != null && !descText.isDisposed()) descText.setText("");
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

    public static void main(String[] args) {
        IssueTracker_v1 app = new IssueTracker_v1();
        app.open();
    }
}