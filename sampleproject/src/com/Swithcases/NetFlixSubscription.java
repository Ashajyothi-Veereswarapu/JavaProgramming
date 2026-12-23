package com.Swithcases;

import java.util.Scanner;

public class NetFlixSubscription {
	
	//Basic	₹149	1 Screen, 720p Video Quality, Mobile & TV
	//Standard	₹299	2 Screens, 1080p Video Quality, Mobile, TV & Laptop
	//Premium	₹499	4 Screens, 4K Video Quality, Mobile, TV & Laptop
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your subscription plan");
		String plan= sc.next();
		switch(plan){
		case "Basic"->{
			System.out.println("price is 149");
			System.out.println("1 screen");
			System.out.println("720p video quality");
			System.out.println("Mobile & TV");
		}
		case "Standard"->{
			System.out.println("price is 299");
			System.out.println("2 screens");
			System.out.println("1080p video quality");
			System.out.println("Mobile & TV & Laptop");
		}
		case"Premium"->{
			System.out.println("price is 499");
			System.out.println("4 screens");
			System.out.println("4k video quality");
			System.out.println("Mobile & TV & Laptop");
		}
		default->System.out.println("invalid plan");
		}

	}

}
