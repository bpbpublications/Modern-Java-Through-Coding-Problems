/**
 * Chapter 3: Exception Handling Examples - Customer Support System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * RunSupportApp
 */
package com.learning.java.chapter3;

public class RunSupportApp {
    public static void main(String[] args) {
        TicketService service = new TicketService();

        // Example 1: Invalid input
        Ticket t1 = new Ticket(null, "App not responding");
        service.createTicket(t1);

        // Example 2: Valid input, simulate file save
        Ticket t2 = new Ticket("CUST1234", "Unable to login");
        service.createTicket(t2);
    }
}
