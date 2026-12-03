package com.sampleproject;
import java.util.Scanner;

public class Calculator1 {
	double a;
	double b;
	void add() {
		System.out.println("addition is :" + (a+b));
	}
	void substract() {
		System.out.println("substraction is:"+ (a-b));
	}
	void multiply() {
		System.out.println("multiplication is:"+ (a*b));
	}
	void divide() {
		if(b>0) {
		System.out.println("division is :"+ a/b);
		}
		else {
			System.err.println("canot perform division");
		}
	}

	void main(String[] args) {

Scanner sc = new Scanner(System.in);
System.out.println("enter your first number");
     a= sc.nextDouble();
     System.out.println("enter your second number");
     b= sc.nextDouble();
     System.out.println("select your operations");
     System.out.println("+ for addition");
         System.out.println("- for substraction ");
     System.out.println(" * for multiplication ");
     System.out.println("/  for division ");

     char oper= sc.next().charAt(0);
     if(oper == '+' ) {
    	 add();
     }
     else if(oper=='-') {
    	 substract();
     }
     else if (oper=='*') {
    	 multiply();
     }
     else if ( oper=='/') {
    	 divide();
     }
     else {
    	 System.out.println("invalid operator");
     }
	}

}
