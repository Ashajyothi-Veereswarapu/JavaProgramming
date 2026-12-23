package com.Constructors;

public class MobileBill {
String brand;
double price;
double discount;
double total;
MobileBill(String a, double b){
	this.brand= a;
	this.price=b;
}
void Discount(double percent) {
	discount=(percent*price)/100;
	System.out.println("discount is:" +  discount);
}
void fprice() {
	total=price-discount;
	System.out.println("total price is:"+ total);
}
	public static void main(String[] args) {
	MobileBill b1 = new MobileBill("realme", 90000);
	
b1.info();
b1.Discount(20);
b1.fprice();
	}
void info() {
	System.out.println("brand is :"+ brand);
	System.out.println("price is :"+ price);
}
}
