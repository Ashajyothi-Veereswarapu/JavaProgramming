package com.ConditionalStatements;

import java.util.Scanner;

public class SingleOrDoubleDigits {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
System.out.println("enter your number");
int num = sc.nextInt();
if(num>=0 && num<=9) {
	System.out.println("single digit number");
}
else {
	if(num>=10&& num<=99) {
		System.out.println("double digit");
	}
	else {
		System.out.println("not a single or double digit");
	}
}
	}

}
