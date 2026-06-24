package com.learning.java.chapter2.creational.singleton;
/*
 * Thread-safe DOUBLE CHECKED LOCKING "DCL mechanism.
 */
public class SingletonDCL {
	 // Volatile ensures visibility of changes to variables across threads
	 private static volatile SingletonDCL instance;
	 
	    private SingletonDCL() {
	        // Initialization logic (if any)
	    }

	    public static SingletonDCL getInstance() 
	    {
	        if (instance == null) 		 // First check (no locking)
	        {                 
	            synchronized (SingletonDCL.class) // Lock only when instance is null
	            {     
	                if (instance == null) 	// Second check (with locking)
	                {          
	                    instance = new SingletonDCL(); // Create singleton instance
	                }
	            }
	        }
	        return instance;  // Return the instance
	    }
}
