/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Food Employee Session Management
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Restaurant Employee
 */
package com.learning.java.chapter4;

import java.time.LocalDateTime;

public class RestaurantEmployee {
    private final String employeeId;
    private final String name;
    private final LocalDateTime loginTime;
    
    public RestaurantEmployee(String employeeId, String name) {
        this.employeeId = employeeId;
        this.name = name;
        this.loginTime = LocalDateTime.now();  // capture login moment
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }
    
    public LocalDateTime getLoginTime() {
        return loginTime;
    }

    @Override
    public String toString() {
        return name + " [ID=" + employeeId + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RestaurantEmployee)) return false;
        RestaurantEmployee other = (RestaurantEmployee) o;
        return employeeId.equals(other.employeeId);
    }

    @Override
    public int hashCode() {
        return employeeId.hashCode();
    }
}