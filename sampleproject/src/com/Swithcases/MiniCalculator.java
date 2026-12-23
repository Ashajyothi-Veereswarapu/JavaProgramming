package com.Swithcases;

import java.util.Scanner;

public class MiniCalculator {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter value of A");
		int a =sc.nextInt();
		System.out.println("Enter value of B");
        int b =sc.nextInt();
        System.out.println("select the operators +,-,*,/,%");
        char op = sc.next().charAt(0);
        switch(op){
        case '+'->System.out.println("Addition two numbers is : " + (a+b));
        case'-'->System.out.println("substraction of two numbers is :" + (a-b));
        case'*'-> System.out.println("multiplication of two numbers is:" + a*b);
        case '/' ->{
        	if(b!=0) {
        		System.out.println("division of two numbers is:" + a/b);
        	}
        	else {
        		System.out.println("cannot divide by zero");
        	}
        	
        }
        case'%'->System.out.println("modulus of two numbers is:" + a%b);
        default->System.out.println("invalid operator in my calculator");
        }
	}

}
