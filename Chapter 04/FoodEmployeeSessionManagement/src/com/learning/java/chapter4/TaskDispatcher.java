/**
 * Chapter 4: Implementing Data Structures Using Java Collections - Task Dispatching System
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * Task Dispatcher
 */
package com.learning.java.chapter4;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class TaskDispatcher {
    private final BlockingQueue<Task> taskQueue = new LinkedBlockingQueue<>(5); // bounded
    private final TaskLogger logger;

    public TaskDispatcher(TaskLogger logger) {
        this.logger = logger;
    }

    public void submitTask(Task task) {
        try {
            taskQueue.put(task); // blocks if full
            logger.log("Submitted: " + task);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void startWorker() {
        Thread worker = new Thread(() -> {
            try {
                while (true) {
                    Task task = taskQueue.take(); // blocks if empty
                    logger.log("Processing: " + task);
                    Thread.sleep(500); // simulate processing
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        worker.setDaemon(true);
        worker.start();
    }
}
