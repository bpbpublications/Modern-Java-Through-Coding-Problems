/**
 * Chapter 3: Exception Handling Examples - Customer Support System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Ticket POJO Class 
 */
package com.learning.java.chapter3;

class Ticket {
    private String customerId;
    private String issue;

    public Ticket(String customerId, String issue) {
        this.customerId = customerId;
        this.issue = issue;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getIssue() {
        return issue;
    }
}



