/**
 * Chapter 10: Multithreading and Concurrency - Liveness Problems
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * DeadLockTransferTest
 */
package com.learning.java.chapter10.LivenessProblems;

public class DeadLockTransferTest {

 public static void main(String[] args) throws InterruptedException {
     final Account AccountX = new Account();
     AccountX.setBalance(8000);

     final Account AccountY = new Account();
     AccountY.setBalance(5000);

     new Thread(new Runnable() {       // ThreadA will acquire lock on AccountX object
         public void run() {
             double transferAmt = 1000;
             System.out.println("ThreadA => Transfer from X to Y :" + transferAmt);
             AccountX.transfer(AccountY, transferAmt);
         }
     }).start();

     new Thread(new Runnable() {       // ThreadB will acquire lock on AccountY object
         public void run() {
             double transferAmt = 2000;
             System.out.println("ThreadB => Transfer from Y to X :" + transferAmt);
             AccountY.transfer(AccountX, transferAmt);
         }
     }).start();
 }
}
