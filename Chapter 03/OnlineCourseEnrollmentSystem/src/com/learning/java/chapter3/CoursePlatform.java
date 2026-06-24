/**
 * Chapter 3: Exception Handling Examples - Online Course Enrollment System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * CoursePlatform
 */
package com.learning.java.chapter3;

public class CoursePlatform {
    public static void main(String[] args) {
        EnrollmentServiceV3 service = new EnrollmentServiceV3();

        try {
            service.enrollStudent("STU202", "DSA101");
        } catch (StudentNotFoundException e) {
            System.out.println("Business exception: " + e.toString());
        } catch (NotificationFailedExceptionV2 e) {
            System.out.println("Notification error: " + e.toString());
            System.out.println("Root cause: " + e.getCause());
        }
    }
}
