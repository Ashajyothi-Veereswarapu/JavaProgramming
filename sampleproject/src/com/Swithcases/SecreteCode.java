package com.Swithcases;

import java.util.Scanner;

public class SecreteCode {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter secrete code");
		int code = sc.nextInt();
		switch(code) {
		case 1234 ->System.out.println("welcomeAdmin");
		case 5678->System.out.println("welcome employee");
		case 999->System.out.println("welcome guest");
		default->System.out.println("Access Denied");
		}

	}

}
