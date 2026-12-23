package com.ConditionalStatements;

import java.util.Scanner;

public class Divisible {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
System.out.println("enter your number");
int a= sc.nextInt();
if(a%5==0) {
	System.out.println("it is divisible by 5");
}
else {
	System.out.println("not divisible by 5");
}
	}

}
