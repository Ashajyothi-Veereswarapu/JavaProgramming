package com.ConditionalStatements;

import java.util.Scanner;

public class Temperature_Else_If {
	//Temperature Classification
	//- Above 35 → "Hot"
	//- Above 25 → "Warm"
	//- Above 15 → "Normal"
	//- 15 or below → "Cold"
	public static void main(String[] args) {
		System.out.println("enter your temperature");
		Scanner sc = new Scanner(System.in);
		float temp = sc.nextFloat();
		if(temp>35) {
			System.out.println("Hot temperature");
		}
		else if (temp>25) {
			System.out.println("temperature is warm");
		}
		else if (temp>15) {
			System.out.println("temperature is normal");

		}
		else {
			System.out.println("cold temperature");
		}
	}

}
