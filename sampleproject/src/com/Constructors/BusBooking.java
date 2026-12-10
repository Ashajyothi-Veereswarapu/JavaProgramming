package com.Constructors;

public class BusBooking {
int bid;
String pname;
String bname;
String source;
String destination;
int seats;
 double amount;
BusBooking(){
	bid=701;
	pname=	"Arjun";
	bname="Orange Travels";
	source=	"Hyderabad";
	destination=	"Vijayawada";
	seats=	2;
	
	amount	=1600.0;
}
BusBooking(int a, String b, String c, String d, String e, int f , double g){
this. bid=a;
	this.pname=b;
	this.bname=c;
	this. source=d;
	this.destination=e;
	this.seats=f;
	 this.amount=g;
}
	public static void main(String[] args) {
		BusBooking b1= new BusBooking();
		b1.info();
		BusBooking b2= new BusBooking(2,"raju","redbus","hyd","kakinada",2,900);
		b2.info();

	}
void info() {
	System.out.println("booking id is:"+ bid);
	System.out.println("passenger name is:"+ pname);
	System.out.println("bus name is:"+ bname);
	System.out.println("source is:"+ source);
	System.out.println("destination is:"+ destination);
	System.out.println("seats :"+ seats);
	System.out.println("amount :"+ amount);
	System.out.println("***********************************************************************************");
}
}
