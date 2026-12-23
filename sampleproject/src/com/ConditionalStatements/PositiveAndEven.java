package com.ConditionalStatements;

import java.util.Scanner;

public class PositiveAndEven {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your number");
		int num = sc.nextInt();
		if(num%2==0 && num>0 ) {
			System.out.println("number is positive and even");
		}
		else {
			System.out.println("not even  and positive number ");
		}
	}

}
