package com.sampleproject;

public class Msample {
	// return_type method_name()
	//Statements;
 static void Welcome() {
	System.out.println("Welcome to java programming");
}
 static void read() {
	 System.out.println("welcome to reading");
 }
 void write() {
	 System.out.println("student can write");
 }
	public static void main(String[] args) {
		Msample.Welcome();
		Msample.read();
		Msample c1=new Msample();
		c1.write();

	}

}
