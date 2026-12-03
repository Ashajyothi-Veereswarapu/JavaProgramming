package com.sampleproject;
import java.util.Scanner;

public class Atm {
	double balance = 15000;
	void deposit (double amount) {
		if (amount>0) {
		System.out.println("balance is"+( balance+amount));
		}
		else{
			System.err.println("enter valid amount");
		}
	}
		void withdraw (double amount) {
			if(amount<balance) {
			System.out.println("balance is :"+ (balance-amount));	
	}
			else {
				System.err.println("insufficient balance");
			}
		}
		void checkbalance() {
			System.out.println("balance is "+ balance);
		}

	 void main(String[] args) {
		System.out.println("select your option");
		System.out.println("1 for check balance");
		System.out.println("2 for deposit");
		System.out.println("3 for withdraw");
		Scanner sc = new Scanner(System.in);
		char opt = sc.next().charAt(0);
		if(opt=='1') {
		checkbalance();
		}
		else if(opt=='2') {
			System.out.println("enter your amount");
			double amount = sc.nextDouble();
			deposit(amount);
			System.out.println("your remaining balance is:"+ (balance+amount));
		}
		else if ( opt== '3') {
			System.out.println("enter your amount");
			double wamount=sc.nextDouble();
			withdraw(wamount);
			System.out.println("your remaining balance is"+( balance - wamount));
		}

	}

}
