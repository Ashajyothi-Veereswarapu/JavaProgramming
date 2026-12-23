package com.ConditionalStatements;
import java.util.Scanner;
public class BiggestNumber {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("enter your first number");
int n1= sc.nextInt();
System.out.println("enter your second number");
int n2= sc.nextInt();
if(n1>n2) {
	System.out.println( n1 + "" + "is biggest number");
}
else {
	System.out.println( n2 + "" +"is biggest number");
}

	}

}
