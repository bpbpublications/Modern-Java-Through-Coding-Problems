package com.learning.java.chapter2;

public class RunRideApp {
	public static void main(String[] args) {
		User rider 	= new User("Gaurav Agarwal");
		User driver = new User("Rahul Gupta");

		Ride ride = new Ride(rider, driver, "Home", "Airport");
		//ride.start();
		ride.start_v2(); // Upgrade our Ride App to use v2 version
	}
}

