/**
 * Chapter 9: Web Scrapping & API Integration - Social Media
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 *To capture Social Media's Album
 */
package com.learning.java.chapter9.API;

public class Album {
    private int userId;
    private int id;
    private String title;
    
    // Getters and Setters
	public int getUserId() {return userId;}
	public void setUserId(int userId) {this.userId = userId;}
	public int getId() {	return id;}
	public void setId(int id) {this.id = id;}
	public String getTitle() {	return title;}
	public void setTitle(String title) {	this.title = title;}
	@Override
	public String toString() {
		return "Album [userId=" + userId + ", id=" + id + ", title=" + title + "]";
	}
    
    
}
