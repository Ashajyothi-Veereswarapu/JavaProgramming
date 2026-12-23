package com.ConditionalStatements;

import java.util.Scanner;

public class ATMPin {

	public static void main(String[] args) {
	int  pin =1234;
	double balance=10000;
	Scanner sc= new Scanner(System.in);
	System.out.println("enter your pin");
	int p = sc.nextInt();
	System.out.println("enter your withdraw amount");
	double amount = sc.nextDouble();
	if(pin==p) {
		if(amount<=balance) {
			System.out.println("withdraw successful");
		}
		else {
			System.out.println("insufficient balance");
		}
		
	}
	else {
		System.out.println("incorrect pin,please enter valid pin");
	}

	}

}
