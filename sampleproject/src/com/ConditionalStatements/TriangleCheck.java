package com.ConditionalStatements;

import java.util.Scanner;

public class TriangleCheck {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("enter side of a triangle");
int a= sc.nextInt();
System.out.println("enter  second side of a triangle");
int b= sc.nextInt();
System.out.println("enter third side of a triangle");
int c= sc.nextInt();
if(a+b>c && b+c>a &&  a+c>b) {
	System.out.println("valid triangle");
	if(a*a+b*b==c*c || a*a+c*c==b*b|| b*b+c*c==a*a ) {
		System.out.println("valid right angle triangle");
	}
	else {
		System.out.println("not right angle triangle");
	}
}
else {
	System.out.println("invalid triangle");
}







	}

}
