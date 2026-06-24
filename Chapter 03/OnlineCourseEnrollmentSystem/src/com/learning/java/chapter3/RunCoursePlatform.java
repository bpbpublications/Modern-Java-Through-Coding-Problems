/**
 * Chapter 3: Exception Handling Examples - Online Course Enrollment System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Course enrollment program 
 */
package com.learning.java.chapter3;

import java.sql.SQLException;

public class RunCoursePlatform {
    public static void main(String[] args) {
    	EnrollmentServiceV2 service = new EnrollmentServiceV2();

        try {
            service.enrollStudent("Sudent004", "DBMS101");
        } catch (SQLException e) {
            System.out.println("Database error occurred: " + e.getMessage());
        } catch (NotificationFailedException e) {
            System.out.println("Notification error occurred: " + e.getMessage());
        }
    }
}
