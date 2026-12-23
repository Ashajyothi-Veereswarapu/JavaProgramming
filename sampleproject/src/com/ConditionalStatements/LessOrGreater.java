package com.ConditionalStatements;

import java.util.Scanner;

public class LessOrGreater {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("enter your number");
int a = sc.nextInt();
if(a>100) {
	System.out.println( a + "" + "greater than hundred");
}
else {
	if(a<100) {
		System.out.println( a + ""+ "less than hundred");
	}
	else {
		System.out.println("equal to 100");
	}
}
	}

}
