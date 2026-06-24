/**
 * Chapter 3: Exception Handling Examples - Online Course Enrollment System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Notification Service - V2
 */
package com.learning.java.chapter3;

class NotificationServiceV2 {
	   public void sendConfirmation(String studentId, String courseId) throws NotificationFailedExceptionV2 {
	        try {
	            // Simulate a technical issue
	            throw new RuntimeException("Email gateway timeout");
	        } catch (RuntimeException e) {
	            throw new NotificationFailedExceptionV2(
	                studentId,
	                courseId,
	                "Failed to send confirmation email",
	                e
	            );
	        }
	    }
}
