package com.learning.java.chapter1;

public class ConditionalBreakpointExample {
    public static void main(String[] args) 
    {
		int[] subjectMarks = {80, 90, 71, 84, 70, 100, 65, 99};
		
		for (int i = 0; i < subjectMarks.length; i++) 
		{
		    int mark = subjectMarks[i];
		    // 👉 Set conditional breakpoint on below line
		    // Condition: mark == 100
		    System.out.println("Processing number: " + mark);
		}
    }
}

