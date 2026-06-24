package com.learning.java.chapter1;

import java.util.ArrayList;

public class MemoryLeakExample {

	public static void main(String[] args) {

        ArrayList<int[]> list = new ArrayList<>();
        
        // Simulating memory leak by continuously adding large arrays
        for (int i = 0; i < 10000; i++) {
            list.add(new int[100000]);
        }
        
        // No nullifying references to large arrays - leading to memory leak
	}
}

