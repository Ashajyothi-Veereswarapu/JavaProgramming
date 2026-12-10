package com.Constructors;

public class Product {
String pname="Mobile";
int quantity=2;
double price=10000;
void display() {
	System.out.println("name of product is:"+ pname);
	System.out.println("cost of product is:"+ price);
	System.out.println("quantity of product is :"+ quantity);
}
void  update(int a) {
	System.out.println("updated quantity is:"+ a);
	
}
double getprice() {
	return price;
}
double total(double a, double b) {
	return a*b;
}
	public static void main(String[] args) {

Product p1= new Product();
p1.display();
 p1.update(5);
double p = p1.getprice();
double t= p1.total(5, p);
System.out.println("total bill is:"+ t);

	}

}
