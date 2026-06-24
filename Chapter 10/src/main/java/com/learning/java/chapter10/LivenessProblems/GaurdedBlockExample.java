/**
 * Chapter 10: Multithreading and Concurrency - Liveness Problems
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description:
 * GaurdedBlockExample
 */
package com.learning.java.chapter10.LivenessProblems;

public class GaurdedBlockExample {
	
	private boolean conditionFlag;
	
	public synchronized void guardedBlock() 
	{	
	    while (!conditionFlag) 
	    { 
	        try 
	        {
	            wait(); // Releases lock and wait
	        } 
	        catch (InterruptedException e) {}
	    }
	    System.out.println("Condition met, proceed with further tasks");
	}
	
	public synchronized void setConditionFlagAndNotifyAll()
	{	    
	    conditionFlag = true; 
	    notifyAll();  
	}

	
	public void guardedBlockNonSync() 
	{	
	    while (!conditionFlag) 
	    { 
	    	// loop until condition is satisfied
	    }
	    System.out.println("Condition met, proceed with further tasks");
	}
	
}
