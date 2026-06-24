package com.learning.java.chapter2;

public class Employee {
    String 	name;
    int 	empId;

    public Employee(String name, int empId) {
        this.name = name;
        this.empId = empId;
    }

    public void calculateSalary() {
        System.out.println("Generic salary calculation");
    }

    public void displayInfo() {
        System.out.println("ID: " + empId + ", Name: " + name);
    }
}
