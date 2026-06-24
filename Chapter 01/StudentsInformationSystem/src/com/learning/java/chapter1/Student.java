package com.learning.java.chapter1;

public class Student {
	private static int rollNoGenerator = 1000;
	int 	rollNo;
	String 	firstName;
	String 	lastName;
	int 	age;
	double 	marks;
	
	public Student(String firstName,String lastName, int age, double marks) {
		this.rollNo 	= rollNoGenerator++;
		this.firstName 	= firstName;
		this.lastName 	= lastName;
		this.age		= age;
		this.marks 		= marks;
	}
	 // Getters
	public int 		getRollNo() 	{return rollNo;}
	public String 	getFirstName() 	{return firstName;}
	public String 	getLastName() 	{return lastName;}
	public int 		getAge() 		{return age;}
	public double 	getMarks() 		{return marks;}
	
	// Setters
	public void setRollNo (int rollNo) 			{ this.rollNo = rollNo; }
	public void setFirstName(String firstName)	{this.firstName = firstName;}
	public void setLastName(String lastName)	{this.lastName = lastName;}
	public void setAge(int age)					{this.age = age;}
	public void setMarks(double marks) 			{this.marks = marks;}

	public void displayStudentDetails() {
        System.out.println("Roll No: " + rollNo + ", Name: " + firstName + " "+ lastName 
        					+", Age: "   + age + ", Marks: " + marks);
	}	
	
	// 👉 Overloaded method - prints partial details based on flag
	public void displayStudentDetails(boolean showFullDetails) {
		if (showFullDetails) {
			displayStudentDetails(); // reuse original method
		} else {
			System.out.println("Roll No: " + rollNo + ", Name: " + firstName + " " + lastName);
		}
	}
	
}