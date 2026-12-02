package com.sampleproject;

public class Calculations {
	//Create a class Calculator.
	//Create these methods://1. addition(int a, int b)//2. subtraction(int a, int b)//3. multiplication(int a, int b)
	//4. division(int a, int b)//5. modulus(int a, int b)// them from main() with different arguments and print the results.
	static void addition(int a,int b,int c , int d) {
		System.out.println("addition is"+(a+b+c+d));
	}
	static void substraction(int a,int b) {
		System.out.println(a-b);
	}
	static void multiplication(int a,int b) {
		System.out.println("multiplication "+ a*b);
	}
	static void mix(String a,int b ) {
		System.out.println (a+ " "+ b);
	}

	public static void main(String[] args) {
		addition(10,20,30,40);
		substraction(20,30);
		multiplication((int)20.0,(int)30.0);
		mix("Asha",20);
		

	}

}
