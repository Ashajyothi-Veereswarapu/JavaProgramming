package com.Constructors;

public class FoodOrder {
int oid;
String cname;
String fname;
double amount ;
FoodOrder(){
	System.out.println("parametrized method called");
	oid=1;
	cname="asha";
	fname="pizza";
	amount=200;
}
FoodOrder(int a, String b, String c, double d){
	this.oid= a;
	this.cname=b;
	this.fname= c;
	this.amount=d;
}

	public static void main(String[] args) {
	
FoodOrder f1= new FoodOrder();
f1.info();
FoodOrder f2= new FoodOrder(2,"jyothi","burger",500);
f2.info();
	}
void info() {
	System.out.println("food id is:"+ oid);
	System.out.println("customer name is :"+ cname);
	System.out.println("food name is :"+ fname);
	System.out.println("amount is:"+ amount);
	System.out.println("******************************************************");
}
}
