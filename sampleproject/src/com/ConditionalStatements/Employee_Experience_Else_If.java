package com.ConditionalStatements;

import java.util.Scanner;

public class Employee_Experience_Else_If {
	//- 10 or above → "Senior Employee"
	//- 5 or above → "Experienced Employee"
	//- 2 or above → "Junior Employee"
	//- Below 2 → "Fresher"
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your job experience");
		int exp = sc.nextInt();
		if(exp>=10) {
			System.out.println("senoir Employee");
		}
		else if(exp>=5) {
			System.out.println("Experienced Employee");
		}
		else if(exp>=2) {
			System.out.println("Junior Employee");
		}
		else {
			System.out.println("Fresher");
		}
	}

}
