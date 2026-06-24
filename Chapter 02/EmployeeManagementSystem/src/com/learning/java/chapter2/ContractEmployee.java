package com.learning.java.chapter2;

public class ContractEmployee extends Employee {
    double contractAmount;

    public ContractEmployee(String name, int empId, double amount) {
        super(name, empId);
        this.contractAmount = amount;
    }

    @Override
    public void calculateSalary() {
        System.out.println("Contract Salary: " + contractAmount);
    }
}
