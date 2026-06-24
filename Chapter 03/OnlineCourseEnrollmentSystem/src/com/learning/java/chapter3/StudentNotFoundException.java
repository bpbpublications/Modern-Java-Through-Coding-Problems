/**
 * Chapter 3: Exception Handling Examples - Online Course Enrollment System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * StudentNotFoundException
 */
package com.learning.java.chapter3;

class StudentNotFoundException extends Exception {
	private static final long serialVersionUID = 1L;
	private String studentId;

    public StudentNotFoundException(String studentId, String message) {
        super(message);
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }

    @Override
    public String toString() {
        return "StudentNotFoundException [studentId=" + studentId + "] - " + getMessage();
    }
}
