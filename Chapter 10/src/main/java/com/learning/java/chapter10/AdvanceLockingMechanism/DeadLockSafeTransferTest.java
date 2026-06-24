/**
 * Chapter 10: Multithreading and Concurrency - Advance Locking Mechanism
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * DeadLockSafeTransferTest
 */
package com.learning.java.chapter10.AdvanceLockingMechanism;

public class DeadLockSafeTransferTest {

    public static void main(String[] args) throws InterruptedException {

        final AccountSafeLock accountX = new AccountSafeLock(); accountX.setBalance(8000);
        final AccountSafeLock accountY = new AccountSafeLock(); accountY.setBalance(5000);
        // Print initial balances
        System.out.println("Initial Balance of AccountX: " + accountX.getBalance());
        System.out.println("Initial Balance of AccountY: " + accountY.getBalance());
        Thread t1 =new Thread(new Runnable() {   // ThreadA will acquire lock on AccountX object
            public void run() {
                double transferAmt = 1000;
                System.out.println("ThreadA => Transfer from X to Y :" + transferAmt);
                accountX.transfer(accountY, transferAmt);
            }
        });

        Thread t2 = new Thread(new Runnable() {   // ThreadB will acquire lock on AccountY object
            public void run() {
                double transferAmt = 2000;
                System.out.println("ThreadB => Transfer from Y to X :" + transferAmt);
                accountY.transfer(accountX, transferAmt);
            }
        });
        t1.start();  t2.start();
       
        // Wait for threads to complete before printing balances
        t1.join();  t2.join();
       
        System.out.println("Final Balance of AccountX: " + accountX.getBalance());
        System.out.println("Final Balance of AccountY: " + accountY.getBalance());
    }
}

