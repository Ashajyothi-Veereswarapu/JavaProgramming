package com.sampleproject;
import java.util.Scanner;
public class Methodr {
	Scanner sc= new Scanner(System.in);
	int result;
int add(int a,int b) {
	result=a+b;
	System.out.println("addition of two numbers is: "+ result);
	return  result;
}
int sub (int a,int b) {
	result= a-b;
	System.out.println("substraction of two numbers is:"+ result);
	return result;
}
	 void main(String[] args) {
		System.out.println("enter your first number");
		int a= sc.nextInt();
		System.out.println("enter your second number");
		int b= sc.nextInt();
         int t1= add(a,b);
         System.out.println("enter your second number");
         int d = sc.nextInt();
         int t2=sub(t1,d);
	}

}
