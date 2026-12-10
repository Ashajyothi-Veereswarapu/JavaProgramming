package com.Constructors;

public class Customer {
int id;
String cname;
int age;
long phone;
Customer(int id, String cname, int age, long phone){
	this.id= id;
	this.cname= cname;
	this.age= age;
	this.phone= phone;
	System.out.println("4 arg constructor called");
}
Customer (int id,String cname,int age){
	this(id,cname,age,99908787866L);
	System.out.println("three arg constructor called");
	
}
Customer(int id,String cname){
	this(id,cname,20);
	System.out.println("two arg constructor called");
}
Customer(int id){
	this(id,"asha");
	System.out.println("one arg constructor called");
	
}
Customer(){
	this(101);
	System.out.println("no arg constructor called");
}
	public static void main(String[] args) {
		System.out.println("main method started");
	Customer c1= new Customer();
	c1.info();

	}
void info() {
	System.out.println("customer id is:"+ id);
	System.out.println("customer name is:"+ cname);
	System.out.println("customer age is:"+ age);
	System.out.println("customer number is:"+ phone);
}
}
