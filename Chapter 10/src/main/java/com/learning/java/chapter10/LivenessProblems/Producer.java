/**
 * Chapter 10: Multithreading and Concurrency - Producer-Consumer
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Producer is emulating the sender entity.
 * 
 */
package com.learning.java.chapter10.LivenessProblems;

import java.util.Random;

public class Producer implements Runnable {
    private MailBox mailBox;

    public Producer(MailBox mailBox) {
        this.mailBox = mailBox;
    }

    public void run() {
        String importantInfo[] = {
            "Monday:    Team meets for presentation prep.",
            "Wednesday: Art materials due for project",
            "Friday:    Practice for science fair",
            "Saturday:  Cleanup and organize materials",
            "Sunday:    Pack models for exhibition"
        };

        Random random = new Random();

        for (int i = 0; i < importantInfo.length; i++) {
            mailBox.put(importantInfo[i]);
            try {
                Thread.sleep(random.nextInt(5000));
            } catch (InterruptedException e) {}
        }
        mailBox.put("DONE");
    }
}
