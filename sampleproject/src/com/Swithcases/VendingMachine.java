package com.Swithcases;

import java.util.Scanner;

public class VendingMachine {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	System.out.println("enter 1 for chips");
	System.out.println("enter 2 for chocolate");
	System.out.println("enter 3 for biscuits");
	System.out.println("enter 4 for cake");
	System.out.println("enter 5 for juice");
String product="";
double price=0;
    int num = sc.nextInt();
    switch(num){
    	case 1-> {System.out.println("selected chips");
    	product="chips";
    	price=20;
    	 }
    	case 2->{
    		System.out.println("selected chocolate");
        	product="chocolate";
        	price=50;
    	}
    	case 3 ->{
    		System.out.println("selected biscuits");
        	product="biscuits";
        	price=30;
    	}
    	case 4->{
    	System.out.println("selected cake");
    	product="cake";
    	price=100;
	}
    	case 5 ->{
    		System.out.println("selected juice");
        	product="juice";
        	price=45;
    	}
default->System.out.println("invalid number");
	}
    System.out.println("product:" + product);
    System.out.println("price:" + price);
    System.out.println("insert amount");
    double amount = sc.nextDouble();
    if(amount>price) {
    	System.out.println("Product dispensed");
    	System.out.println("change:" +(amount-price));
    }
    else if (amount==price) {
    	System.out.println("product dispensed");
    	System.out.println("ThankYou");
    }
    else {
    	System.out.println("insufficient amount");
    	System.out.println("you need to pay:" + ( price-amount)+" rupees more ");
    }
    
   
    
	}
}
