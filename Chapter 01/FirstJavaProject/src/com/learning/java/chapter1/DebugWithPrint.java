package com.learning.java.chapter1;

public class DebugWithPrint {
	public static void main(String[] args) {
		int x = 4;
		int y = 0;
		System.out.println("Before Changing : y = " + y);   // Debug line
		y = x + 3;
		System.out.println("After Changing  : y = " + y); // Debug line
		int z = x * y;
		System.out.println("Final z = x * y : " + z); 	// Debug line
	}
}