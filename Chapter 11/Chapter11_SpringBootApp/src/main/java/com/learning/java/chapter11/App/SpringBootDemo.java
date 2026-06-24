package com.learning.java.chapter11.App;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication 
public class SpringBootDemo {

	public static void main(String[] args) {
		System.out.println("**** Starting First Spring Boot Application ****");
		SpringApplication.run(SpringBootDemo.class, args);	
		System.out.println("**** Spring Boot Application Stopped ****");
	}
}

