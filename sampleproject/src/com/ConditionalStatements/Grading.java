package com.ConditionalStatements;

import java.util.Scanner;

public class Grading {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your marks percentage");
		double marksp= sc.nextDouble();
		if(marksp<0||marksp>100) {
			System.out.println("invalid percentage");
		}
		else if(marksp>=90 && marksp<=100 ){
			System.out.println("grade A");
		}
		else if(marksp>=80 && marksp<=89) {
			System.out.println("Grade B");
		}
		else if(marksp>=70 && marksp<=79) {
			System.out.println("Grade c");
		}
		else if (marksp>=60 && marksp<=69) {
			System.out.println("Grade D");
		}
		else {
			System.out.println("you are failed");
		}
	}

}
