package com.Swithcases;

import java.util.Scanner;

public class EmployeeRoles {
	//Role Code	Employee Role	Permissions
	//1	Developer	Write Code, Modify Code, Debug Code
	//2	Tester	Test Application, Find Bugs, Create Test Reports
	//3	Manager	Assign Tasks, Approve Leaves, View Reports
	//4	HR	Manage Employees, Recruitment, Approve Leave Records
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter 1 for developer");
		System.out.println("enter 2 for Tester");
		System.out.println("enter 3 for manager");
		System.out.println("enter 4 for HR");
		int role = sc.nextInt();
		switch(role) {
		case 1->{
			System.out.println("selected Developer role");
			System.out.println("role of developer is to  ");
			System.out.println("1.write code");
			System.out.println("2.Modify code");
			System.out.println("3.Debug code");
}
		case 2->{
			System.out.println("selected Testerrole");
			System.out.println("role of Tester is to  ");
			System.out.println("1.Test Applications");
			System.out.println("2.Find Bugs");
			System.out.println("3.Create Test Reports");
}
		case 3->{
			System.out.println("selected Manager role");
			System.out.println("role of Manager is to  ");
			System.out.println("1.Assign Tasks");
			System.out.println("2.Approve Leaves");
			System.out.println("3.View Reports");
}
		case 4->{
			System.out.println("selected HR role");
			System.out.println("role of HR  is to  ");
			System.out.println("1.Manage Employees");
			System.out.println("2.Recruitment");
			System.out.println("3.Approve leave records");
}
		default->System.out.println("enter invalid number");
		}
		}
		

	}


