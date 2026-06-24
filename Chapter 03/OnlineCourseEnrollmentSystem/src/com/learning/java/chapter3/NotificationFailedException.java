/**
 * Chapter 3: Exception Handling Examples - Online Course Enrollment System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * NotificationFailedException
 */
package com.learning.java.chapter3;

public class NotificationFailedException extends Exception 
{
	private static final long serialVersionUID = 1L;

	public NotificationFailedException(String message) {
        super(message);
    }
}
