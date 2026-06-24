/**
 * Chapter 10: Multithreading and Concurrency - Producer-Consumer
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Mailbox (single Slot) which can hold only single message at a time.
 * Producer is emulating the sender entity and consumer is emulating the reader entity.
 * Producer thread must not attempt to deliver new data if the consumer hasn't retrieved the old data.
 * Consumer thread must not attempt to retrieve the data before the producer thread has delivered it
 */
package com.learning.java.chapter10.LivenessProblems;

public class MailBox {
    
    private String message; // Message sent from producer to consumer
    /*
     * True, if consumer should wait for producer to send message 
     * False, if producer should wait for consumer to retrieve message
     */
    private boolean empty = true;

    public synchronized String take() {
        // Wait until message is available
        while (empty) {
            try {
                wait();
            } catch (InterruptedException e) {}
        }      
        empty = true; // Toggle status
        notifyAll(); // Notify producer about status change
        return message;
    }

    public synchronized void put(String message) {
        // Wait until message has been retrieved
        while (!empty) {
            try {
                wait();
            } catch (InterruptedException e) {}
        }  
        empty = false;           // Toggle status
        this.message = message; // Store message       
        notifyAll(); // Notify consumer about status change
    }
}
