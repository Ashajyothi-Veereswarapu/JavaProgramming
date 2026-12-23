package com.Constructors;

public class Products {
	String productname;
	double price;
	

	Products(){
		
	}
	Products(String productname,double price){
		this.productname=productname;
		this.price=price;
	}
	Products(Products p1){
		this.productname=p1.productname;
		this.price=p1.price;
	}
	public static void main(String[] args) {
	Products p1= new Products("Laptop",85000);
        p1.info();
        Products p2 = new Products(p1);
        p2.info();
        Products p3= new Products(p1);
        p3.info();
	}
void info() {
	System.out.println("name of product is:"+ productname);
	System.out.println("price of product is :"+ price);
}
}
