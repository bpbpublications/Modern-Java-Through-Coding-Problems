/**
 * Chapter 3: Exception Handling Examples - Online Course Enrollment System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * The EnrollmentService class invokes the validator and catches the 
 * specific exceptions - V2
 */
package com.learning.java.chapter3;

import java.sql.SQLException;

public class EnrollmentServiceV2 {
    private EnrollmentRepository repository = new EnrollmentRepository();
    private NotificationService  notifier   = new NotificationService();

    public void enrollStudent(String studentId, String courseId)
            throws SQLException, NotificationFailedException {

        // Assume validation was already done
        repository.saveEnrollment(studentId, courseId);
        notifier.sendConfirmation(studentId, courseId);

        System.out.println("Enrollment and confirmation completed for " + studentId);
    }
}
