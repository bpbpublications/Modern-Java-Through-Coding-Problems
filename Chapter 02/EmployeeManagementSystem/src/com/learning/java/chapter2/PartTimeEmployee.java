package com.learning.java.chapter2;

public class PartTimeEmployee extends Employee{
    int hoursWorked;
    double hourlyRate;

    public PartTimeEmployee(String name, int empId, int hours, double rate) {
        super(name, empId);
        this.hoursWorked = hours;
        this.hourlyRate = rate;
    }

    @Override
    public void calculateSalary() {
        System.out.println("Part-Time Salary: " + (hoursWorked * hourlyRate));
    }
}
