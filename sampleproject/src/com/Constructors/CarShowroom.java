package com.Constructors;

public class CarShowroom {
int carid;
String brand;
String model;
double price;
String fueltype;
CarShowroom(){
	System.out.println("no arg constructor called");
	carid= 101;
	brand= "hyundai";
	model="creta";
	price= 555000;
	fueltype="petrol";
	
}
CarShowroom(int a, String b){
	this.carid= a;
	this.brand=b;
}
CarShowroom(int a , String b, String c){
	this.carid=a;
	this.brand=b;
	this.model=c;
}
	public static void main(String[] args) {
		System.out.println("main method started");
CarShowroom c1=new CarShowroom();
	c1.cinfo();
	CarShowroom c2= new CarShowroom(102,"tata");
	c2.cinfo();
	CarShowroom c3= new CarShowroom(103,"reliance","benz");
	c3.cinfo();
	System.out.println("main method ended");
	}
void cinfo() {
	System.out.println("car id is :"+ carid);
	System.out.println("car brand is :"+ brand);
	System.out.println("car model is :"+ model);
	System.out.println("car price is:"+ price);
	System.out.println("fuel type is:"+ fueltype);
	System.out.println("************************************************************************************");
	
}
}
