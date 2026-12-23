package com.sampleproject;

public class Operations {
	static int a=10;
	static int b=20;
	
	static void addition() {
		a= a+b;
		System.out.println(a);
	}
	static void substraction() {
		a=a-b;
		System.out.println(a);
	}
	static void multiplication() {
		b=a*b;
		System.out.println(b);

	}
	static void division() {
		b=b/2;
		System.out.println(b);

		
	}

	public static void main(String[] args) {
		addition();
		substraction();
		multiplication();
		division();

	}

}
