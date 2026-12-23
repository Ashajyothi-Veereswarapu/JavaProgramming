package com.Constructors;

 public class Animal {
String bread="German shepard";
int age= 4;
Animal(String a, int b){
	System.out.println("animal parametrized constructor called");
}
	public static void main(String[] args) {
	System.out.println("Animal class main method started");
	System.out.println("Animal class main method ended");

	}

}
 class Dog extends Animal{
	String bread="police dog";
	int age=6;
	Dog(){
		System.out.println("class no arg constructor called");
	}
	public static void main(String[] args) {
		System.out.println("dog class mainmethod started");
		Dog d1= new Dog();
		// d1.info();
	}
	void info() {
		System.out.println("bread of dog is :" +this. bread);
		System.out.println("age of dog is:"+ this.age);
		System.out.println("*****************************************");
		System.out.println("bread of dog is :" +super. bread);
		System.out.println("age of dog is:"+ super.age);
	}
}
