package com.sampleproject;
//ask user to enter food price.
//Ask delivery charges.
//Create a method to calculate GST (5%).
// a method to calculate final bill.
//Display complete bill details.
import java.util.Scanner;
public class FoodOrder {
Scanner sc = new Scanner(System.in);
	 void main(String[] args) {
		double foodprice =foodprice();
     double deliverycharges=deliverycharges();
     double gstamount= gst(foodprice);
     System.out.println("gst amount is :"+ gstamount);
     double totalbill = finalbill(foodprice,deliverycharges,gstamount);
     System.out.println("the final ="+ totalbill);
	}
double foodprice() {
	System.out.println("enter your food price");
	return sc.nextDouble();
}
double deliverycharges() {
	System.out.println("enter delivery charges");
	return sc.nextDouble();
}
double gst(double a) {
	return( a*5)/100;
}
double finalbill(double a, double b , double c) {
	return a+b+c;
}
}
