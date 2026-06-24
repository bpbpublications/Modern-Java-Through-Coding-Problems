/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Food Employee Session Management
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Run Employee Session Application
 */
package com.learning.java.chapter4;

public class RunEmployeeSessionApp {
    public static void main(String[] args) {
        EmployeeSessionManager manager = new EmployeeSessionManager();

        manager.login("E001", "Sudhir");
        manager.login("E002", "Sudha");
        manager.login("E003", "Pramod");
        manager.login("E004", "Alka");

        manager.printActiveEmployees();
        manager.logout("E002");
        manager.logout("E004");
        
        manager.login("E005", "Gaurav");

        manager.printActiveEmployees();

        manager.printSessionLog();
    }
}
