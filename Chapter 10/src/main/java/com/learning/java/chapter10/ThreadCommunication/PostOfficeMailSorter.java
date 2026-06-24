/**
 * Chapter 10: Multithreading and Concurrency - Thread Communication
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * PostOfficeMailSorter
 */
package com.learning.java.chapter10.ThreadCommunication;

public class PostOfficeMailSorter {
    public static void main(String[] args) throws InterruptedException {
        final Object mailbox = new Object();

        Thread mailSorter = new Thread(() -> {
            synchronized (mailbox) {
                System.out.println("[MailSorter]  Lock acquired. Waiting for mail");
                try {
                    mailbox.wait(); // waits until notified
                    System.out.println("[MailSorter]  Woke up! Mail has arrived.");
                    Thread.sleep(4000); // simulate processing
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("[MailSorter]  Mail arrived! Processing mail");
        });

        Thread deliveryVan = new Thread(() -> {
            synchronized (mailbox) {
                System.out.println("[DeliveryVan] Lock acquired. Delivering mail");
                mailbox.notify(); // notify MailSorter
                System.out.println("[DeliveryVan] Mail delivered, notified MailSorter");
            }
        });

        mailSorter.start();
        Thread.sleep(500); // ensure MailSorter starts and waits
        deliveryVan.start();
    }
}

