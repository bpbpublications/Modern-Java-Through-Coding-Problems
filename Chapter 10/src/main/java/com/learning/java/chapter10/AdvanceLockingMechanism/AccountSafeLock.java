/**
 * Chapter 10: Multithreading and Concurrency - Advance Locking Mechanism
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Account Safe Lock
 */
package com.learning.java.chapter10.AdvanceLockingMechanism;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class AccountSafeLock {

    private double balance;
    public final Lock lock = new ReentrantLock();

    public double getBalance() {return balance; }
    public void setBalance(double balance) {this.balance = balance; }
    public void withdraw(double amount) { balance = balance - amount; }
    public void deposit(double amount) { balance = balance + amount;}
    
    // Deadlock-safe transfer
    public void transfer(AccountSafeLock targetAcct, double transferAmount) {
        while (!acquireLocks(targetAcct)) {
            Thread.yield(); // allow other threads to run
        }
        try {
            this.withdraw(transferAmount);
            targetAcct.deposit(transferAmount);
        } finally { // Unlock both accounts
            this.lock.unlock(); targetAcct.lock.unlock();
        }
    }
    // Acquire both locks safely
    public boolean acquireLocks(AccountSafeLock targetAcct) {
        Boolean myLock    = false;
        Boolean otherLock = false;
        try 
        {
            myLock    = this.lock.tryLock();
            otherLock = targetAcct.lock.tryLock();
        } 
        finally
        {
            if (!(myLock && otherLock)) 
            {
                if (myLock) {
                    this.lock.unlock();
                }
                if (otherLock) {
                    targetAcct.lock.unlock();
                }
            }
        }
        return myLock && otherLock;
    }
}

