package com.learning.java.chapter1;

import java.util.logging.Logger;

public class DebugWithLogging {
	// Create a logger instance
    private static final Logger logger = Logger.getLogger(DebugWithLogging.class.getName());

    public static void main(String[] args) 
    {
		int[] subjectMarks = {80, 90, 71, 84, 70, 100, 65, 99};
		
		for (int i = 0; i < subjectMarks.length; i++) 
		{
		    int mark = subjectMarks[i];
		    logger.info("Current mark: " + mark);
		}
		logger.info("All marks processed.");
    }
}

