package com.learning.java.chapter3;

public class EnrollmentServiceV3 {
    private NotificationServiceV2 notifier = new NotificationServiceV2();

    public void enrollStudent(String studentId, String courseId)
            throws StudentNotFoundException, NotificationFailedExceptionV2 {

        if (studentId == null || studentId.isEmpty()) {
            throw new StudentNotFoundException(studentId, "Student ID is missing or invalid");
        }

        // Assume other steps are successful
        notifier.sendConfirmation(studentId, courseId);
    }
}
