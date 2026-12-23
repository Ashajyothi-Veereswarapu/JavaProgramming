package com.ConditionalStatements;

import java.util.Scanner;

public class Password {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String password="JAVA123";
		System.out.println("enter password");
		
		String s1 = sc.next();
		if(s1.equals(password)) {
			System.out.println("correct password");
		}
		else {
			System.out.println("incorrect  password,please enter correct");
		}
		}

}
