package com.ConditionalStatements;

import java.util.Scanner;

public class ElectricityBill {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your units of current consumed");
         int units =sc.nextInt();
         if(units<=0) {
        	 System.out.println("enter invalid units");
         }
         else if(units>0 && units<=50) {
        	 System.out.println("electricity bill you need to pay is :" + units*0.50);
         }
         else if (units>=51 && units <=150) {
        	 System.out.println("electricity bill you need to pay is :" + units*0.75);

         }
         else if (units>=151 && units <=250) {
        	 System.out.println("electricity bill you need to pay is :" + units*1.20);

         }
         else {
        	 System.out.println("electricity bill you need to pay is :" + units*1.50);

         }
	}

}
