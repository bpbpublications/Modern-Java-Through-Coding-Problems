package com.learning.java.chapter1;

public class StudentsManager {

	public static void main(String[] args) {

		Student s1 = new Student("Gaurav", "Agarwal", 40, 88.88);
		Student s2 = new Student("Sudha", "Gupta", 42, 82.22);
		Student s3 = new Student("Asvika", "Agarwal", 42, 72.12);
		
        // Display details
        System.out.println("Full Student Records:");
        s1.displayStudentDetails();
        s2.displayStudentDetails();
        s3.displayStudentDetails();
        
        // 👉 Calling Overloaded method
		System.out.println("\nBrief Student Records:");
		s1.displayStudentDetails(false);
		s2.displayStudentDetails(false);
		s3.displayStudentDetails(false);
	}
}

