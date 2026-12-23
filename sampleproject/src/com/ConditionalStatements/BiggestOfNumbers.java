package com.ConditionalStatements;

import java.util.Scanner;

public class BiggestOfNumbers {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
System.out.println("enter first number");
int a= sc.nextInt();
System.out.println("enter second  number");
int b= sc.nextInt();
System.out.println("enter third  number");
int c = sc.nextInt();
if(a>b&& a>c)
{
	System.out.println(a + " is biggest number");
}
else {
	if(b>c) {
		System.out.println( b + "is biggest number");
	}
	else {
		System.out.println( c + "is biggest number");
	}
}
	}

}
