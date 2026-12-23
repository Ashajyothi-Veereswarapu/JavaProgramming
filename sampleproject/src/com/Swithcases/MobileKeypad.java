package com.Swithcases;

import java.util.Scanner;

public class MobileKeypad {
	public static void main(String[] args) {
		System.out.println("enter the number on your keypad,you will get the alphabets on it");
		Scanner sc = new Scanner(System.in);
		int num = sc.nextInt();
		switch(num) {
		case 2->System.out.println("ABC");
		case 3->System.out.println("DEF");
		case 4->System.out.println("GHI");
		case 5->System.out.println("JKL");
		case 6->System.out.println("MNO");
		case 7->System.out.println("PQRS");
		case 8->System.out.println("TUV");
		case 9->System.out.println("WXYZ");
		default-> System.out.println("invalid number ");
		}
		

	}

}
