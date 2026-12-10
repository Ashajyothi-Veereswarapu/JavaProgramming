package com.Constructors;

public class Mobile {
  String brand;
 String model;
 String color;
int ram;
 int storage;
double price;
Mobile(){
	 brand="realme";
	  model="realme p1 5g";
	  color="red";
	  ram= 8;
	  storage = 256;
	 price = 17000;
}
Mobile(String brand, String model){
	this.brand= brand;
	this.model= model;
}
Mobile(String brand, String model,String color){
	this.brand= brand;
	this.model= model;
	this.color= color;
}
Mobile(String brand,String model,String color,int ram){
	this.brand= brand;
	this.model=model;
	this.color=color;
	this.ram=ram;
}
Mobile(String brand,String model,String color,int ram,int storage,double price){
	this.brand= brand;
	this.model=model;
	this.color=color;
	this.ram=ram;
	this.storage= storage;
	this.price=price;
}
	public static void main(String[] args) {
Mobile m1= new Mobile();
m1.info();
Mobile m2= new Mobile("oppo","oppo pro");
m2.info();
Mobile m3 = new Mobile("redme","redme lite","green");
m3.info();
Mobile m4= new Mobile("vivo", "vivo p1","skyblue",16);
m4.info();
Mobile m5= new Mobile("oneplus","one plus premium","orange",16,256,50000);
m5.info();
	}
void info() {
	System.out.println("brand of mobile:"+ brand);
	System.out.println("model of mobile:"+ model);
	System.out.println("color of mobile:"+ color);
	System.out.println("ram of mobile:"+ ram);
	System.out.println("storage of mobile:"+ storage);
	System.out.println("price of mobile:"+ price);
	System.out.println("********************************************************************");
}
}
