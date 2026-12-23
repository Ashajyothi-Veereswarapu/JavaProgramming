package com.Swithcases;

import java.util.Scanner;

public class HospitalDepartment {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to hospital");
		System.out.println("enter 1 for general department");
		System.out.println("enter 2 for pharmacy department");
		System.out.println("enter 3 for emergency department");
		int num = sc.nextInt();
		switch(num) {
		case 1->{
			System.out.println("General department selected");
			System.out.println("consultation fees is 1000");
			System.out.println("it is  at the second floor of the building");
		}
		case 2->{
			System.out.println("selected pharmacy department");
			System.out.println("please collect your prescribed medicine at the pharmacy counter");
			System.out.println("it is at the ground floor of the building");
		}
		case 3->{
			System.out.println("emergency selected");
			System.out.println("consultation fees is 1500");
			System.out.println("it is at the first floor of the building");

		}
		}

	}

}
