package com.ConditionalStatements;

import java.util.Scanner;

public class Discount {
// 25. Shopping amount 5000 kanna ekkuva ayithe 20% discount, otherwise no discount.

	public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
System.out.println("enter your amount");
double amount = sc.nextDouble();
if(amount>5000) {
	System.out.println("20 percent discount applied");
	double discount = 5000*20/100;
	System.out.println("discount amount is :" + discount);
	double finalamount=amount-discount;
	System.out.println("final amount is" + finalamount);
}
else {
	System.out.println("no discount applied");
	System.out.println("final amount is:" + amount);
}
	}

}
