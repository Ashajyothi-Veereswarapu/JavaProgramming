package com.sampleproject;
import java.util.Scanner;
public class EmployeeSalary {
	Scanner sc= new Scanner(System.in);

	 void main() {
		 double basic= getbasic();
			double hra= hra();
			double mealcoupn= mealcoupn();
			double pf= getpf();
			double totalsalary = basic+hra+mealcoupn+pf;
			System.out.println("totalsalary is : "+totalsalary );
	}
	double getbasic() {
		System.out.println("enter your basic salary");
		double basic=0.0;
		basic=sc.nextDouble();
		return basic;
	}
	double hra() {
		System.out.println("enter your hra");
		double hra=sc.nextDouble();
		return hra;
	}
	double mealcoupn() {
		System.out.println("enter your meal coupn");
		double mealcoupn= sc.nextDouble();
		return mealcoupn;
	}
	double getpf() {
		System.out.println("enter your pf amount");
		return sc.nextDouble();
	}

}
