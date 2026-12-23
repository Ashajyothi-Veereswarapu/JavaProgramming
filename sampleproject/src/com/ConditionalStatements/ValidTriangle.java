package com.ConditionalStatements;

import java.util.Scanner;

public class ValidTriangle {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("enter side of triangle");
	int a = sc.nextInt();
	System.out.println("enter second side of triangle");
	int b = sc.nextInt();
	System.out.println("enter third side of triangle");
	int c = sc.nextInt();
	// sum of two sides must be greater than third side
if(a+b>c&& b+c>a && a+c>b) {
	System.out.println(" valid triangle");
}
else {
	System.out.println("invalid triangle");
}
	}

}
