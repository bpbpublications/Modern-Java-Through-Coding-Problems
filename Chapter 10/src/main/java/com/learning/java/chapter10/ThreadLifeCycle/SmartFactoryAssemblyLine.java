/**
 * Chapter 10: Multithreading and Concurrency - Thread LifeCycle
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * SmartFactoryAssemblyLine
 */
package com.learning.java.chapter10.ThreadLifeCycle;

public class SmartFactoryAssemblyLine {

    // Robot task - implements Runnable
    static class Robot implements Runnable {
        private final String name;
        private int tasksCompleted = 0;

        public Robot(String name) {
            this.name = name;
        }

        @Override
        public void run() {
            try {
                for (int i = 1; i <= 5; i++) {
                    // Check if interrupted before starting task
                    if (Thread.currentThread().isInterrupted()) {
                        System.out.println("[" + name + "] Interrupted before starting task #" + i);
                        break;
                    }

                    System.out.println("[" + name + "] Working on task #" + i);
                    
                    Thread.sleep(2000); // Simulate assembly time

                    tasksCompleted++;

                    // Yield occasionally to let other robots run
                    if (i % 2 == 0) {
                        System.out.println("[" + name + "] Yielding to other robots...");
                        Thread.yield();
                    }
                }
            } catch (InterruptedException e) {
                System.out.println("[" + name + "] Interrupted during sleep! Cleaning up...");
                Thread.currentThread().interrupt(); // Preserve interrupt status
            }

            System.out.println("[" + name + "] Finished. Tasks completed: " + tasksCompleted);
        }

        public int getTasksCompleted() {
            return tasksCompleted;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("**** Smart Factory Assembly Line Starting ****");

        // Create robot threads
        Robot robotA = new Robot("Robot-A");
        Robot robotB = new Robot("Robot-B");

        Thread threadA = new Thread(robotA);
        Thread threadB = new Thread(robotB);

        threadA.setPriority(Thread.NORM_PRIORITY + 1);
        threadB.setPriority(Thread.NORM_PRIORITY);

        // Start robots
        threadA.start();
        threadB.start();

        // Main thread waits for Robot-A to finish before doing quality check
        threadA.join();
        System.out.println("[Main] Robot-A finished, starting quality check...");

        // Simulate an emergency that interrupts Robot-B while running
        Thread.sleep(2000);
        System.out.println("[Main] Emergency! Interrupting Robot-B...");
        threadB.interrupt();

        // Wait for Robot-B to finish cleanup
        threadB.join();

        System.out.println("[Main] Assembly line completed.");
        System.out.println("[Summary] Robot-A completed tasks: " + robotA.getTasksCompleted());
        System.out.println("[Summary] Robot-B completed tasks: " + robotB.getTasksCompleted());
    }
}

