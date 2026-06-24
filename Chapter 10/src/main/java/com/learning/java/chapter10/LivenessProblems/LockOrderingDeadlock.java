/**
 * Chapter 10: Multithreading and Concurrency - Liveness Problems
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * LockOrderingDeadlock
 */
package com.learning.java.chapter10.LivenessProblems;

public class LockOrderingDeadlock {

    private final Object objectA = new Object();
    private final Object objectB = new Object();

    public void AB() {
        try {
            synchronized (objectA) {
                System.out.println("Inside method AB() : Acquired ObjectA");
                Thread.sleep(10);
                synchronized (objectB) {
                    System.out.println("Inside AB : Acquired ObjectB");
                }
            }
        } catch (Exception ex) {
        }
    }

    public void BA() {
        synchronized (objectB) {
            System.out.println("Inside method BA() : Acquired ObjectB");
            synchronized (objectA) {
                System.out.println("Inside BA : Acquired ObjectA");
            }
        }
    }

    public static void main(String[] args) {

        final LockOrderingDeadlock object1 = new LockOrderingDeadlock();

        new Thread(new Runnable() {  // Thread t1
            // This will acquire lock on A first then B
            public void run() { object1.AB(); }
        }).start();

        
        new Thread(new Runnable() {  // Thread t2
            // This will acquire lock on B first then A
            public void run() { object1.BA(); }
        }).start();
    }
}
