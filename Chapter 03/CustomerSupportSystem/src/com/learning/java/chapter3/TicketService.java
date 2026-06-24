/**
 * Chapter 3: Exception Handling Examples - Customer Support System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * TicketService
 */
package com.learning.java.chapter3;

import java.io.FileWriter;
import java.io.IOException;
import java.lang.System.Logger;
import java.lang.System.Logger.Level;

class TicketService {
    private static final Logger logger = System.getLogger(TicketService.class.getName());

    public void createTicket(Ticket ticket) {
        try {
            if (ticket.getCustomerId() == null || ticket.getCustomerId().isEmpty()) {
                throw new IllegalArgumentException("Customer ID is missing.");
            }

            saveToFile(ticket);
            logger.log(Level.INFO, "Ticket created for customer: " + ticket.getCustomerId());

        } catch (IllegalArgumentException e) {
            logger.log(Level.WARNING, "Invalid input while creating ticket: " + e.getMessage(), e);
        } catch (IOException e) {
            logger.log(Level.ERROR, "Failed to save ticket for customer: " + ticket.getCustomerId() + " due to " + e.getMessage());
        }
    }

    private void saveToFile(Ticket ticket) throws IOException {
        // Simulate file write
        FileWriter writer = new FileWriter("ticket_" + ticket.getCustomerId() + ".txt");
        writer.write("Issue: " + ticket.getIssue());
        writer.close();
    }
}
