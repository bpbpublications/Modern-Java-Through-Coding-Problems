/**
 * Chapter 7: Build/Test CRUD Application - CLI
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description: 
 */
package com.learning.java.chapter7.CLI;

import java.io.Console;

public class ConsoleInputExample {
    public static void main(String[] args) {
        Console console = System.console();
        if (console == null) {
            System.err.println("No console available. Use Scanner instead!");
            return;
        }
        String user = console.readLine("Enter your name: ");
        char[] password = console.readPassword("Enter your password: ");
        System.out.println("Hello, " + user + "! Your password length is " + password.length);
    }
}

