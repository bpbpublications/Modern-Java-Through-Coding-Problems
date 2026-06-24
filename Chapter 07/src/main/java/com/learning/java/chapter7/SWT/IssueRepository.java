/**
 * Chapter 7: Build and Test CRUD Applications CLI to GUI - Issue tracker with SWT
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description: This class encapsulates all database-related operations for the Issue Tracker application,
 * including schema initialization and CRUD functionality. It uses JDBC with prepared statements
 * to ensure safe and efficient access to the underlying SQLite database.
 */
package com.learning.java.chapter7.SWT;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class IssueRepository implements AutoCloseable {
    private static final String DB_URL = "jdbc:sqlite:IssueTracker.db";
    private final Connection connection;

    public IssueRepository() {
        try {
            this.connection = DriverManager.getConnection(DB_URL);
            initSchema();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void initSchema() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS issues (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT NOT NULL, " +
                "description TEXT, " +
                "severity TEXT DEFAULT 'Medium', " +  // New column with default
                "created_at TEXT DEFAULT CURRENT_TIMESTAMP)";
        try (Statement stmt = connection.createStatement()) {
            stmt.executeUpdate(sql);
        }
    }

    public void addIssue(Issue issue) throws SQLException {
        String sql = "INSERT INTO issues (title, description, severity) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, issue.getTitle());
            ps.setString(2, issue.getDescription());
            ps.setString(3, issue.getSeverity());
            ps.executeUpdate();
        }
    }

    public void updateIssue(Issue issue) throws SQLException {
        if (issue.getId() == null) throw new IllegalArgumentException("Issue id required.");
        String sql = "UPDATE issues SET title = ?, description = ?, severity = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, issue.getTitle());
            ps.setString(2, issue.getDescription());
            ps.setString(3, issue.getSeverity());
            ps.setInt(4, issue.getId());
            ps.executeUpdate();
        }
    }

    public void deleteIssue(int id) throws SQLException {
        String sql = "DELETE FROM issues WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public List<Issue> listIssues(String query) throws SQLException {
        boolean hasQuery = query != null && !query.isBlank();
        String sql = "SELECT id, title, description, severity, created_at FROM issues";
        if (hasQuery) sql += " WHERE title LIKE ? OR description LIKE ? OR severity LIKE ?";
        sql += " ORDER BY id ASC";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            if (hasQuery) {
                String like = "%" + query + "%";
                ps.setString(1, like);
                ps.setString(2, like);
                ps.setString(3, like);
            }
            List<Issue> list = new ArrayList<>();
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Issue issue = new Issue();
                    issue.setId(rs.getInt("id"));
                    issue.setTitle(rs.getString("title"));
                    issue.setDescription(rs.getString("description"));
                    issue.setSeverity(rs.getString("severity"));
                    String ts = rs.getString("created_at");
                    if (ts != null && !ts.isBlank()) {
                        try {
                            issue.setCreatedAt(LocalDateTime.parse(ts, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                        } catch (Exception ignore) { issue.setCreatedAt(null); }
                    }
                    list.add(issue);
                }
            }
            return list;
        }
    }

    @Override
    public void close() {
        try {
            if (connection != null && !connection.isClosed()) connection.close();
        } catch (SQLException ignore) {}
    }
}
