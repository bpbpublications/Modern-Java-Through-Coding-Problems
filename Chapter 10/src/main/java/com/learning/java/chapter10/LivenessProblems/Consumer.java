/**
 * Chapter 10: Multithreading and Concurrency - Liveness Problems
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Consumer
 */
package com.learning.java.chapter10.LivenessProblems;

import java.util.Random;

public class Consumer implements Runnable {
    private MailBox mailBox;

    public Consumer(MailBox mailBox) {
        this.mailBox = mailBox;
    }

    public void run() {
        Random random = new Random();
        for (String message = mailBox.take(); !message.equals("DONE"); message = mailBox.take()) {
            System.out.format("MESSAGE RECEIVED: %s%n", message);
            try {
                Thread.sleep(random.nextInt(5000));
            } catch (InterruptedException e) {}
        }
    }
}
