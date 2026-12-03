package com.sampleproject;
import java.util.Scanner;

public class BakAccount {
	double balance= 10000;

	 void main(String[] args) {
		 Scanner m = new Scanner(System.in);
		// System.out.println("enter your deposit amount");
		// double amount= m.nextDouble();
	 System.out.println("enter your with draw amount");
        double wamount= m.nextDouble();
        withdraw(wamount);

		 
		 
	}
 void deposit(double amount) {
	 if (amount>0) {
	 System.out.println(balance+amount);
	 }
	 else {
		 System.err.println("enter valid amount");
	 }
 }
	 void withdraw(double amount) {
		 if (amount<balance) {
		 System.out.println(" balance is "+ (balance-amount));
	 }
		 else {
			 System.err.println("insufficient balance to withdraw");
		 }
 
}
}
