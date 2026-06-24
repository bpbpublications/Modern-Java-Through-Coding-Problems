/**
 * Chapter 7: Build and Test CRUD Applications CLI to GUI - Expense tracker using BufferedReader
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description: Represents an Expense entity in the expense tracking application.
 * This class serves as a simple data model (POJO) that stores
 * expense-related information such as category, monetary amount,
 * and the date on which the expense occurred.
 * 
 * It leverages Java's LocalDate API to handle date values in a
 * type-safe and immutable manner, making it suitable for modern Java 17 applications.
 * 
 */
package com.learning.java.chapter7.CLI;

import java.time.LocalDate;

public class Expense 
{
    String category;
    double amount;
    LocalDate date;
	
    Expense(String category, double amount, LocalDate date) {
        this.category = category;
        this.amount = amount;
        this.date = date;
    }
	
    @Override
    public String toString() {
        return String.format("Category: %s, Amount: %.2f, Date: %s", category, amount, date);
    }
}