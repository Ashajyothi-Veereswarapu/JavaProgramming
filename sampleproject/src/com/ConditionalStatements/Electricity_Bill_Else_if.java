package com.ConditionalStatements;

import java.util.Scanner;

public class Electricity_Bill_Else_if {
	//Based on units consumed:
		//- Above 500 → "High Bill"
		//- Above 300 → "Medium Bill"
		//- Above 100 → "Normal Bill"
		//- 100 or below → "Low Bill"
	public static void main(String[] args) {
		System.out.println("enter your consumed units of current");
		Scanner sc = new Scanner(System.in);
		int units = sc.nextInt();
		if(units>500) {
			System.out.println("High bill");
		}
		else if(units>300) {
			System.out.println("Medium Bill");
		}
		else if(units>100) {
			System.out.println("Normal Bill");
		}
		else {
			System.out.println("Low Bill");
		}
	}

}
