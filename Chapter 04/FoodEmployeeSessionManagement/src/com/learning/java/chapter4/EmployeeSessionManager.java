/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Food Employee Session Management
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Employee Session Manager
 */
package com.learning.java.chapter4;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;


public class EmployeeSessionManager {
    private final List<RestaurantEmployee> sessionLog = new CopyOnWriteArrayList<>();
    private final Set<RestaurantEmployee> activeEmployees = new CopyOnWriteArraySet<>();
    private final Map<String, String> employeeNameMap = new ConcurrentHashMap<>();

    public void login(String employeeId, String name) {
        RestaurantEmployee emp = new RestaurantEmployee(employeeId, name);
        sessionLog.add(emp);
        activeEmployees.add(emp);
        employeeNameMap.put(employeeId, name);
    }

    public void logout(String employeeId) {
        activeEmployees.removeIf(e -> e.getEmployeeId().equals(employeeId));
        System.out.println("\n"+ employeeNameMap.get(employeeId) + " Logging out --- "  );
        employeeNameMap.remove(employeeId);
    }

    public void printSessionLog() {
        System.out.println("\n--- Employee Login History ---");
        sessionLog.forEach(emp -> {
            System.out.println(emp + " | Logged in at: " + emp.getLoginTime());
        });
    }

    public void printActiveEmployees() {
        System.out.println("\n--- Active Employees ---");
        activeEmployees.forEach(System.out::println);
    }
    
    public List<RestaurantEmployee> getActiveEmployees() {
        return new ArrayList<>(activeEmployees); // or sessionLog if you want full list
    }

    public boolean isActive(String employeeId) {
        return employeeNameMap.containsKey(employeeId);
    }
}