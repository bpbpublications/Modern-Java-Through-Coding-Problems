/**
 * Chapter 3: Exception Handling Examples - Online Course Enrollment System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * EnrollmentException
 */
package com.learning.java.chapter3;

//Custom Exceptions
class EnrollmentException extends Exception {
	private static final long serialVersionUID = 1L;

	public EnrollmentException(String message, Throwable cause) {
        super(message, cause);
    }
}