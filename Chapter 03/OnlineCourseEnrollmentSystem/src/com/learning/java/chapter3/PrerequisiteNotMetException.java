/**
 * Chapter 3: Exception Handling Examples - Online Course Enrollment System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * PrerequisiteNotMetException
 */
package com.learning.java.chapter3;

//Custom Exceptions
class PrerequisiteNotMetException extends Exception 
{
	private static final long serialVersionUID = 1L;

	public PrerequisiteNotMetException(String message) 
    {
        super(message);
    }
}