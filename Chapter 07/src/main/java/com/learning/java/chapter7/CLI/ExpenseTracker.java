/**
 * Chapter 7: Build and Test CRUD Applications CLI to GUI - Expense tracker using BufferedReader
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description: This simple command-line expense tracker demonstrates reading user input
 * with {@code BufferedReader}, parsing dates with {@code DateTimeFormatter},
 * and maintaining an in-memory list of {@code Expense} entries.
 */
package com.learning.java.chapter7.CLI;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class ExpenseTracker 
{
    private static List<Expense> expenses = new ArrayList<>();
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    
    public static void main(String[] args) throws IOException
    {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String choice;

        do {
            System.out.println("\n**** Expense Tracker Menu ****");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Get Total Expenses");
            System.out.println("4. Exit");
            System.out.print("Enter choice (1-4): ");

            choice = reader.readLine();
            if (choice == null) { // EOF (e.g., ctrl-D), treat as exit
                System.out.println("\nInput closed — exiting.");
                break;
            }
            choice = choice.trim();

            switch (choice) {
                case "1": addExpense(reader);   break;             
                case "2": viewExpenses(); 		break;
                case "3": getTotalExpenses();   break;
                case "4": System.out.println("Exiting!"); break;      
                default:
                    System.out.println("Invalid option. Please enter 1-4.");
            }
        } while (!choice.equals("4"));
    }

    private static void addExpense(BufferedReader reader) throws IOException {        
        String category;
        while (true) {
            System.out.print("Enter category (e.g., Food, Travel, Fees): ");
            String line = reader.readLine();
            if (line == null) {
                System.out.println("Input closed — aborting add.");
                return;
            }
            category = line.strip();
            if (!category.isBlank()) break;
            System.out.println("Category cannot be blank. Please enter a valid category.");
        }
        
        double amount = 0;
        while (true) 
        {
            System.out.print("Enter amount: ");
            try {
                amount = Double.parseDouble(reader.readLine());
                if (amount < 0) throw new NumberFormatException("Negative amount not allowed");
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a positive number");
            }
        }

        LocalDate date = null;
        while (date == null) 
        {
            System.out.print("Enter date (dd-MM-yyyy) or leave blank for today: ");
            String dateInput = reader.readLine();

            if (dateInput.isBlank()) {
                date = LocalDate.now();
            } else {
                try {
                    date = LocalDate.parse(dateInput, DATE_FORMAT);
                } catch (DateTimeParseException e) {
                    System.out.println("Invalid date format. Please enter date in dd-MM-yyyy format.");
                }
            }
        }

        Expense expense = new Expense(category, amount, date);
        expenses.add(expense);
        System.out.println("Expense added: " + expense);
    }

    private static void viewExpenses() 
    {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded.");
            return;
        } 
        System.out.println("Recorded Expenses:");
        expenses.forEach(System.out::println);
    }

    private static void getTotalExpenses()
    {
        double total = 0;
        for (Expense e : expenses) {
            total += e.amount;
        }
        System.out.printf("Total Expenses: %.2f%n", total);
    }
}

