package com.Constructors;

public class Vehicle {
String name="kiya";
String color="orange";
	public static void main(String[] args) {
System.out.println("vehicle main method started");
System.out.println("main method ended");

	}

}
class Bike extends Vehicle{
	String name="pulser";
	String color="yellow";
	public static void main(String[]args) {
		System.out.println("car method started");
		Bike c1 = new Bike ();
				c1.info();
		
	}
	void info() {
	System.out.println("name of a car is:"+this. name);
	System.out.println("color of car is:"+ this.color);
	System.out.println("********************************************");
	System.out.println("name of a car is:"+super. name);
	System.out.println("color of car is:"+ super.color);
	}
}