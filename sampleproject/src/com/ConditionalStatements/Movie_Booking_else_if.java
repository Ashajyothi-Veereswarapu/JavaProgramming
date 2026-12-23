package com.ConditionalStatements;

import java.util.Scanner;

public class Movie_Booking_else_if {
	//Based on age:
	//	- Below 5 → "Free Ticket"
	//	- 5–12 → "Child Ticket"
	//	- 13–19 → "Teen Ticket"
	//- 20–59 → "Adult Ticket"
	//- 60 or above → "Senior Citizen Ticket"
	public static void main(String[] args) {
		System.out.println("Enter your age");
		Scanner sc = new Scanner(System.in);
		int age = sc.nextInt();
		if (age<0) {
			System.out.println("invalid age");
		}
		else if(age>=0 && age<5) {
			System.out.println("free ticket");
		}
		else if(age>=5 && age<=12) {
			System.out.println("child ticket");

		}
		else if (age>=13 && age<=19) {
			System.out.println("Teen Ticket");

		}
		else if(age>=20 && age<=59) {
			System.out.println("adult Ticket");

		}
		else {
			System.out.println("senoir citizen ticket");
		}
	}

}
