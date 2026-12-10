package com.Constructors;

public class Car {
	static String type ="vehicle";
String brand;
String model;
String color;
double price;

Car(){
	System.out.println("no arg constructor called");
	brand="tata";
	model="kiya";
	color="green";
	price= 1000000;
	type="red";
			
}
{
	System.out.println("hi good morning");
}
Car(String model, String color){
	System.out.println("two arg constructor called");
	this.model=model;
	this.color = color;
}
Car(String color, double price){
	this.color = color;
	this.price= price;
}
Car (String brand, String model,String color,double price,String type){
	this.brand=brand;
	this.model=model;
	this.color=color;
	this.price=price;
	this.type=type;
}


	
	 public static  void main(String[] args) {
	Car c1= new Car();
      c1.info();
      Car c2= new Car();
      c2.info();
      Car c3= new Car("reliance","green");
      c3.info();
      Car c4= new Car("MOTORALA","RED");
      c4.info();
      Car c5= new Car("green",2000000);
      c5.info();
    Car c6 =  new Car("moto","yellow");
    c6.info();
    Car c7= new Car("oppo","premium","red",209099999,"3 wheeler");
    c7.info();
      
	}
void info() {
	System.out.println("brand of a car :"+ brand);
	System.out.println("model of car:"+ model);
	System.out.println("color of car:"+ color);
	System.out.println("price of a car :"+ price);
	System.out.println("type is:"+type);
	System.out.println("******************************************************************************************");
}
}
