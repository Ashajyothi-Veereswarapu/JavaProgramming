package com.ConditionalStatements;

import java.util.Scanner;

public class ShoopingCart_Elseif {
	// Based on shopping amount:
	//	- 10000 or above → "30% Discount"
	//	- 5000 or above → "20% Discount"
	//	- 2000 or above → "10% Discount"
	//	- Below 2000 → "No Discount"
	public static void main(String[] args) {
		System.out.println("enter shopping amount");
       Scanner sc = new Scanner(System.in);
       double amount = sc.nextDouble();
       if(amount<0) {
    	   System.out.println("invalid amount");
       }
       else  if(amount>=10000) {
    	   System.out.println("30% discount applicable");
       }
       else if (amount>=5000) {
    	   System.out.println("20 discount applicable");

       }
       else if (amount>=2000) {
    	   System.out.println("10% discount applicable");

       }
       else {
    	   System.out.println("no discount");
       }
	}

}
