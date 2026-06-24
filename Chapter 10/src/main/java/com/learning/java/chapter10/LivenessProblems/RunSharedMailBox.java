/**
 * Chapter 10: Multithreading and Concurrency - Liveness Problems
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * RunSharedMailBox
 */
package com.learning.java.chapter10.LivenessProblems;

public class RunSharedMailBox {
    public static void main(String[] args) {
        MailBox mailBox = new MailBox();
        System.out.format("**** Starting Shared MailBox system ****%n");
        (new Thread(new Producer(mailBox))).start();
        (new Thread(new Consumer(mailBox))).start();
    }
}
