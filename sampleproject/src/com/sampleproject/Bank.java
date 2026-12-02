package com.sampleproject;

public class Bank {
	//Create a class Bank.

	//Create these methods:
	//1. welcome() – Print "Welcome to ABC Bank".
	//2. displayBankName() – Print bank name.
	//3. displayInterestRate() – Print interest rate.
	//4. Call all methods from main().
	//5. Call static methods using class name and object reference.
	//6. Call one instance method using an object.
	static void  welcome() {
		System.out.println("welcome to State Bank Of India"); 
	}
	public static void main(String[] args) {
		System.out.println("main method started");
		Bank b1= new Bank();
		Bank.welcome();
		b1.welcome();
		b1.displaybankname();
		b1.displayintrestrate();
		
		System.out.println("main method ended");
	}
	void displaybankname() {
		System.out.println("State Bank Of India");
	}
	void displayintrestrate() {
		System.out.println("intrest rate is 2");
	}

}
