/**
 * Chapter 3: Exception Handling Examples - Online Course Enrollment System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Notification Service
 */
package com.learning.java.chapter3;

//Notification Service
class NotificationService {
 public void sendConfirmation(String studentId, String courseId) throws NotificationFailedException {
     // Simulate notification failure
     throw new NotificationFailedException("Unable to send confirmation to student " + studentId);
 }
}
