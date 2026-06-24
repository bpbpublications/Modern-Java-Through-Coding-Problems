/**
 * Chapter 7: Build and Test CRUD Applications CLI to GUI - Issue tracker with SWT
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description: This class is designed to support CRUD operations. 
 * This class acts as a simple data model (POJO) that encapsulates issue-related details such as title, 
 * description, severity level, and creation timestamp.
 */
package com.learning.java.chapter7.SWT;

import java.time.LocalDateTime;

public class Issue {

    private Integer			id;
    private String 			title;
    private String 			description;
    private String 			severity; 
    private LocalDateTime 	createdAt;

    public Issue() {}

    public Issue(Integer id, String title, String description, String severity, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.severity = severity;
        this.createdAt = createdAt;
    }

    // New constructor for when ID and createdAt are not given
    public Issue(String title, String description, String severity) {
        this(null, title, description, severity, null);
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return id + ": " + title + " (" + severity + ")";
    }
}
