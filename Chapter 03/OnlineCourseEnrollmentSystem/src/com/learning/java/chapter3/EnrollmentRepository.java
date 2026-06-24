package com.learning.java.chapter3;

import java.sql.SQLException;

//Enrollment Repository
public class EnrollmentRepository {
    public void saveEnrollment(String studentId, String courseId) throws SQLException {
        // Simulate DB failure
        throw new SQLException("Failed to insert enrollment into database for course " + courseId);
    }
}
