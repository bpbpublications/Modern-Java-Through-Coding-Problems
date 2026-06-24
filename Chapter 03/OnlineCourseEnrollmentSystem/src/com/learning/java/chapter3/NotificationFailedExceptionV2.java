/**
 * Chapter 3: Exception Handling Examples - Online Course Enrollment System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 *NotificationFailedException - V2
 */
package com.learning.java.chapter3;

public class NotificationFailedExceptionV2 extends Exception {

	private static final long serialVersionUID = 1L;
	private String studentId;
    private String courseId;

    public NotificationFailedExceptionV2(String studentId, String courseId, String message, Throwable cause) {
        super(message, cause);
        this.studentId = studentId;
        this.courseId = courseId;
    }

    @Override
    public String toString() {
        return "NotificationFailedException [studentId=" + studentId +
               ", courseId=" + courseId + "] - " + getMessage();
    }
}
