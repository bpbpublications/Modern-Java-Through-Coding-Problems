/**
 * Chapter 3: Exception Handling Examples - Online Course Enrollment System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Course enrollment program 
 */
package com.learning.java.chapter3;

public class RunEnrollmentSystem {
    public static void main(String[] args) {
        EnrollmentService service = new EnrollmentService();

        try 
        {
            service.enrollStudent("STU101", "JAVA101");
        } 
        catch (EnrollmentException e) 
        {
            System.out.println("Handled in main: " + e.getMessage());
            e.printStackTrace(); // shows original cause too
        }
    }
}
