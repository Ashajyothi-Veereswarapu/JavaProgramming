package com.sampleproject;
//create a ShoppingMall class.//Get customer name// Get mobile number.//Get price of product 1.
 //Get price of product 2.//Get price of product 3.// Get price of product 4.// Calculate total amount.
 //Get discount percentage.//Calculate discount amount.//Calculate final bill.
import java. util.Scanner;
public class ShoppingCart {
	Scanner sc = new Scanner(System.in);
	

   void main(String[] args) {
   String cname= Customername();
   long mob= mobilenumber();
   double p1= product1();
   double p2= product2();
   double p3= product3();
   double p4=product4();
   double totalamount=p1+p2+p3+p4;
   double dp=getdiscount();
   double dpamount= (dp*totalamount)/100;
   System.out.println("discount amount is:"+ dpamount);
   System.out.println("total amount is :" + totalamount);
   System.out.println("your final bill is:"+( totalamount-dpamount));
	}
	String Customername() {
		System.out.println("enter your name");
		String cname=sc.next();
		return cname;
	}
	long mobilenumber() {
		System.out.println("enter your mobile number");
		return sc.nextLong();
	}
	double product1() {
		System.out.println("enter your product1 price");
		return sc.nextDouble();
	}
	double product2() {
		System.out.println("enter your product2 price");
		return sc.nextDouble();
	}
	double product3() {
		System.out.println("enter your product3 price");
		return sc.nextDouble();
	}
	double product4() {
		System.out.println("enter your product4 price");
		return sc.nextDouble();
	}
	double getdiscount() {
		System.out.println("enter your discount percentaage");
		return sc.nextDouble();
	}
	
}
