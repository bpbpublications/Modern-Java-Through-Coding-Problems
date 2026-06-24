package com.learning.java.chapter2.creational.singleton;

public class Singleton {
	private static Singleton instance;
	
	private Singleton()
	{
		// Make the construction private
	}	
	public static Singleton getInstance()
	{
		if(instance == null)  //1:Check if instance is created   
		{
			instance = new Singleton(); //2:Create Singleton instance
		}
		return instance;     //3:Return existing or newly created instance  
	}
}
