package com.ConditionalStatements;

import java.util.Scanner;

public class Marks {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
System.out.println("enter your marks");
int m = sc.nextInt();
if(m>=35) {
	System.out.println("you have passed the exam");
}
else {
	System.out.println("you have failed the exam");
}
	}

}
