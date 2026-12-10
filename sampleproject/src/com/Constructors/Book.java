package com.Constructors;

public class Book {
String title;
double price;
int pages;
Book(String title,double price,int pages){
	this.title=  title;
	this.price= price;
	this.pages= pages;
	System.out.println("three arg constructor called");
}

Book(String title,double price){
	this(title,price,80);
	System.out.println("two arg constructor called");
}

Book(String title){
	this(title,20000);
	System.out.println("one arg constructor called");
}

Book(){
	this("astrology");
	System.out.println("no arg constructor called");
}
	public static void main(String[] args) {
	System.out.println("main method started");
Book b1= new Book();
 b1.info();
	}



void info() {
	System.out.println("title of book is : "+ title);
	System.out.println("price of book is: "+ price);
}
}
