/**
 * Chapter 3: Exception Handling Examples - Online Course Enrollment System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * The EnrollmentService class invokes the validator and catches the specific exceptions
 */
package com.learning.java.chapter3;

public class EnrollmentService {
    public void enrollStudent(String studentId, String courseId) throws EnrollmentException {
        try 
        {
            // Simulate data
            boolean hasPrerequisite = false;
            int currentSeats = 50;
            int maxSeats = 50;

            CourseValidator.validate(courseId, hasPrerequisite, currentSeats, maxSeats);
            System.out.println("Enrollment successful for student: " + studentId);

        } catch (InvalidCourseException | CourseFullException | PrerequisiteNotMetException e) {
            // Rethrow with context
            throw new EnrollmentException("Enrollment failed for student " + studentId + ": " + e.getMessage(), e);
        }
    }
}
