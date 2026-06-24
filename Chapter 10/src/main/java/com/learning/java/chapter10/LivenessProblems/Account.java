/**
 * Chapter 10: Multithreading and Concurrency - Liveness Problems
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Account PoJo
 */
package com.learning.java.chapter10.LivenessProblems;

public class Account {

 double balance;

 public double getBalance() {
     return balance;
 }

 public void setBalance(double balance) {
     this.balance = balance;
 }

 public synchronized void withdraw(double amount) {
     balance = balance - amount;
 }

 public synchronized void deposit(double amount) {
     balance = balance + amount;
 }

 public synchronized void transfer(Account targetAcct, double transferAmount) {
     try {
         Thread.sleep(1000);
     } catch (InterruptedException e) {
     }
     this.withdraw(transferAmount);
     targetAcct.deposit(transferAmount);
     System.out.println("Amount transferred successfully "+ transferAmount);
 }
}
