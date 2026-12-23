package com.ConditionalStatements;

import java.util.Scanner;

//Based on withdrawal amount:
// 10000 or above → Print "High Withdrawal"
// 5000 or above → Print "Medium Withdrawal"
// 1000 or above → Print "Low Withdrawal"
// Below 1000 → Print "Minimum Withdrawal"
public class Atm_ElseIf {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your withdrawl amount");
		double amount=sc.nextDouble();
		if(amount<=0) {
			System.out.println("invalid amount");
		}
		else if(amount>=10000) {
			System.out.println("High Withdrawl");
		}
		else if (amount>=5000) {
			System.out.println("Medium withdrawl");
		}
		else if(amount>=1000) {
			System.out.println("Low Withdrawl");
		}
		else {
			System.out.println("Minimun withdrawl");
		}
	}

}
