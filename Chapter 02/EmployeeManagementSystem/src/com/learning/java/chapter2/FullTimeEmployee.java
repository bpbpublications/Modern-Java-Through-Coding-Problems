package com.learning.java.chapter2;

public class FullTimeEmployee extends Employee{
	
    double monthlySalary;

    public FullTimeEmployee(String name, int empId, double salary) {
        super(name, empId);
        this.monthlySalary = salary;
    }

    @Override
    public void calculateSalary() {
        System.out.println("Full-Time Salary: " + monthlySalary);
    }

}
