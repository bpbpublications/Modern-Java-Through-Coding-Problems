/**
 * Chapter 7: Build/Test CRUD Application - CLI
 * 
 * Author: Gaurav Agarwal
 * Version: 1.0
 * 
 * Description: 
 */
package com.learning.java.chapter7.CLI;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferedReaderInput {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter your name: ");
        String name = reader.readLine();

        System.out.print("Enter your age: ");
        int age = Integer.parseInt(reader.readLine());

        System.out.println("Hello, " + name + ". You are " + age + " years old.");
    }
}
