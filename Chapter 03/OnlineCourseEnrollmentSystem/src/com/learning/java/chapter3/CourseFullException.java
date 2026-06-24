/**
 * Chapter 3: Exception Handling Examples - Online Course Enrollment System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * CourseFullException
 */
package com.learning.java.chapter3;

//Custom Exceptions
class CourseFullException extends Exception {

	private static final long serialVersionUID = 1L;

	public CourseFullException(String message) {
        super(message);
    }
}
