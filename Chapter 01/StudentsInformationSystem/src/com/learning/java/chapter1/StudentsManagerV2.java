package com.learning.java.chapter1;
public class StudentsManagerV2 {
	public static void main(String[] args) {
		Student s1 = new Student("Gaurav", "Agarwal", 40, 88.88);
		Student s2 = new Student("Shreyansh", "Gupta", 42, 82.22);
		
		// 👉 Using overloaded display method
        System.out.println("Full Student Records:");
        s1.displayStudentDetails(true);
        s2.displayStudentDetails(true);

		System.out.println("\nBrief Student Records:");
		s1.displayStudentDetails(false);
		s2.displayStudentDetails(false);
		
		// 👉 Call overloaded main methods manually
		System.out.println("\nCall overloaded main method with int param:");
		main(4);
		
		System.out.println("\nCall overloaded main method with custom Student array:");
		Student[] students = {s1, s2};
		main(students);
	}
	// Overloaded main method - accepts an int
	public static void main(int count) {
		System.out.println("This is overloaded main with int count = " + count);
	}	
	
	// Overloaded main method - accepts Student array
	public static void main(Student[] students) {
		System.out.println("This is overloaded main with Student array:");
		for (Student s : students) {
			s.displayStudentDetails(false);
		}
	}
}