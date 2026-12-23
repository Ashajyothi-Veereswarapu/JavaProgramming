package com.ConditionalStatements;

import java.util.Scanner;

public class TemperatureCheck {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter your temperture");
		int tem= sc.nextInt();
		if(tem>35) {
			System.out.println("temperature is hot");
		}
		else {
			if(tem<20) {
				System.out.println("temperature is cold");
			}
			else {
				System.out.println("temperature is normal");
			}
		}
	}

}
