/**
 * Chapter 3: Exception Handling Examples - Secure Loan Application
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * AppLoggerJUL using JUL logging mechanism
 */
package com.learning.java.chapter3;

import java.util.logging.Logger;
import java.util.logging.Level;

public class AppLoggerJUL {

    private static final Logger JUL_LOGGER = Logger.getLogger(AppLoggerJUL.class.getName());

    public static void info(String appId, String message) {
    	JUL_LOGGER.log(Level.INFO, "[Application: " + appId + "] " + message);
    	
    }

    public static void error(String appId, String message, Throwable cause) {
    	JUL_LOGGER.log(Level.SEVERE, "[Application: " + appId + "] " + message + " - Cause: " + cause);
    }
}

