/**
 * Chapter 3: Exception Handling Examples - Online Course Enrollment System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * InvalidCourseException
 */
package com.learning.java.chapter3;

//Custom Exceptions
class InvalidCourseException extends Exception 
{
	private static final long serialVersionUID = 1L;

	public InvalidCourseException(String message)
	{
		super(message);
	}
}