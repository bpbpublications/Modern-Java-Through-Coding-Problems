package com.learning.java.chapter2.creational.singleton;

public class SingletonV2 {
	private static SingletonV2 instance;
	
	private SingletonV2()
	{
		// Make the construction private
	}	
	public static synchronized SingletonV2 getInstance()
	{
		if(instance == null)  
		{
			instance = new SingletonV2(); 
		}
		return instance;    
	}
}
