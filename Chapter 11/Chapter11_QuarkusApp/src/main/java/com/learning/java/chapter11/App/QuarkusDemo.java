package com.learning.java.chapter11.App;


import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.annotations.QuarkusMain;

//@QuarkusMain 
public class QuarkusDemo {

	public static void main(String[] args) {
		System.out.println("**** Starting First Quarkus Application ****");
		Quarkus.run(args);
		System.out.println("**** Quarkus Application Stopped ****");
	}
}

