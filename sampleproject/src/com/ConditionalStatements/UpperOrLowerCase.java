package com.ConditionalStatements;

import java.util.Scanner;

public class UpperOrLowerCase {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your character");
		char ch = sc.next().charAt(0);
		if(ch>='A' && ch<='Z') {
			System.out.println("it is upper case letter");
			
		}
		else {
			if(ch >='a' && ch <='z') {
				System.out.println("it is lower case letter");
			}
			else {
			System.out.println("not an alphabet");
		}

	}

}
}

