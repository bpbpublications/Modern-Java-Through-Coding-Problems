/**
 * Chapter 3: Exception Handling Examples - Online Course Enrollment System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * The CourseValidator class performs all validation and throws specific 
 * exceptions for invalid course IDs, missing prerequisites, or full courses.
 */
package com.learning.java.chapter3;

public class CourseValidator {
    public static void validate(String courseId, boolean hasPrerequisite, int currentSeats, int maxSeats)
            throws InvalidCourseException, CourseFullException, PrerequisiteNotMetException {

        if (courseId == null || courseId.isEmpty()) {
            throw new InvalidCourseException("Course ID is missing.");
        }

        if (!hasPrerequisite) {
            throw new PrerequisiteNotMetException("Student has not completed prerequisites.");
        }

        if (currentSeats >= maxSeats) {
            throw new CourseFullException("Course is already full.");
        }
    }
}