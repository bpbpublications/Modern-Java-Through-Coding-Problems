/**
 * Chapter 10: Multithreading and Concurrency - Thread LifeCycle
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * SmartHomeAutomationSystem
 */
package com.learning.java.chapter10.ThreadLifeCycle;

public class SmartHomeAutomationSystem {

    // Temperature Monitor - Extends Thread
    static class TemperatureMonitor extends Thread {
        @Override
        public void run() {
            System.out.println("[" + getName() + "] Thread Started with priority " + getPriority());
            try {
                for (int i = 1; i <= 3; i++) {
                    double temperature = 20 + Math.random() * 10; // simulate random temperature
                    System.out.printf("[" + getName() + "]"+ " Current Temperature: %.2f°C%n", temperature);
                    Thread.sleep(2000); // simulate delay
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("[" + getName() + "]" + " Thread Stopped....");
        }
    }

    // Smoke Detector - Implements Runnable
    static class SmokeDetector implements Runnable {
        @Override
        public void run() {
            Thread.currentThread().setName("SmokeDetector");
            Thread.currentThread().setPriority(Thread.MAX_PRIORITY); // most critical
            String currThreadName = Thread.currentThread().getName();
            System.out.println("[" + currThreadName + "] Thread Started with priority " + Thread.currentThread().getPriority());
            try {
                for (int i = 1; i <= 3; i++) {
                    boolean smokeDetected = Math.random() > 0.8; // 20% chance
                    if (smokeDetected) {
                        System.out.println("["+currThreadName + "]"+" ALERT! Smoke detected!");
                    } else {
                        System.out.println("["+currThreadName + "]"+" Air is clear.");
                    }
                    Thread.sleep(2500);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("["+currThreadName + "]"+" Thread Stopped....");
        }
    }

    public static void main(String[] args) {
    	String mainThread = Thread.currentThread().getName();
        System.out.println("**** Java Smart Home Automation System Initializing ****");
        System.out.println("[" + mainThread +"] Thread Started");

        // 1️.Thread by extending Thread class
        TemperatureMonitor tempMonitor = new TemperatureMonitor();
        tempMonitor.setName("TemperatureMonitor");
        tempMonitor.setPriority(Thread.NORM_PRIORITY + 2); // slightly higher than normal

        // 2️. Thread by implementing Runnable
        Thread smokeDetector = new Thread(new SmokeDetector());

        // 3️. Thread using Lambda Expression (Runnable) - Smart Light Controller
        Thread lightController = new Thread(() -> {
            Thread.currentThread().setName("SmartLightController");
            Thread.currentThread().setPriority(Thread.NORM_PRIORITY); // normal
            String currThreadName = Thread.currentThread().getName();
            System.out.println("["+currThreadName + "] Thread Started with priority " + Thread.currentThread().getPriority());
            try {
                for (int i = 1; i <= 3; i++) {
                    boolean motionDetected = Math.random() > 0.5; // 50% chance
                    if (motionDetected) {
                        System.out.println("["+currThreadName + "]"+ " Motion detected — Lights ON");
                    } else {
                        System.out.println("["+currThreadName + "]"+" No motion — Lights OFF");
                    }
                    Thread.sleep(1500);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("["+currThreadName + "]" + " Thread Stopped....");
        });

        System.out.println("[" + mainThread +"] Starting all devices");
        tempMonitor.start();
        smokeDetector.start();
        lightController.start();
        System.out.println("[" + mainThread +"] Started all devices");
    }
}
