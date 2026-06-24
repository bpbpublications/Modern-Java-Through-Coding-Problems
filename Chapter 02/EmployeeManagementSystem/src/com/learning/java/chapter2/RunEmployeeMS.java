package com.learning.java.chapter2;

public class RunEmployeeMS {

	public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee("Gaurav", 101, 50000);
        Employee e2 = new PartTimeEmployee("Rahul",  102, 80, 300);
        Employee e3 = new ContractEmployee("Sudha",  103, 40000);

        e1.displayInfo();
        e1.calculateSalary(); // Dynamic dispatch
        e2.displayInfo();
        e3.calculateSalary(); // Dynamic dispatch
        e3.displayInfo();
        e3.calculateSalary(); // Dynamic dispatch
	}
}
