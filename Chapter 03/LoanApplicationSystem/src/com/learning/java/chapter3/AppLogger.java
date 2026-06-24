/**
 * Chapter 3: Exception Handling Examples - Secure Loan Application
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * AppLogger  using System.getLogger logging mechanism
 */
package com.learning.java.chapter3;

import java.lang.System.Logger;
import java.lang.System.Logger.Level;

public class AppLogger {
    private static final Logger logger = System.getLogger(AppLogger.class.getName());

    public static void info(String appId, String message) {
        logger.log(Level.INFO, "[Application: " + appId + "] " + message);
    }

    public static void error(String appId, String message, Throwable cause) {
        logger.log(Level.ERROR, "[Application: " + appId + "] " + message + " - Cause: " + cause);
    }
}

