package com.Constructors;

public class Fruit {
 int id;
 String name;
 String color;
 double price;
 
  Fruit(int a, String b, String c, double d) {

	this.id = a;
	this.name = b;
	this.color = c;
	this.price =d;
	System.out.println("4 arg constructor called");
}
 Fruit(int a, String b,String c){
	 this(a,b,c,20);
	 System.out.println("3 arg constructor called");
 }
 Fruit(int a, String b){
	 this(a,b,"red");
	System.out.println("2 arg constructor called");
 }
 Fruit(int a){
	this(a,"apple");
	 System.out.println("1 arg constructor called");
 }
 Fruit(){
	 this(1);
	 System.out.println("no arg constructor called");
 }
	public static void main(String[] args) {
	System.out.println("main method started");
	Fruit f= new Fruit();
	f.info();

	}
void info() {
	System.out.println("fruit id is:"+ id);
	System.out.println("fruit name is:"+ name);
	System.out.println("color of fruit is:"+ color);
	System.out.println("price od fruit is:"+ price);
}
}
