package com.Constructors;

public class RoomBooking {
int bid;
String cname;
String roomtype;
int roomno;
int ndays;
double amount;
RoomBooking(){
	bid=1;
	cname="Asha";
	roomtype="deluxe";
	roomno=201;
	ndays=5;
	amount=90000;
}
RoomBooking(int a,String b, String c, int d, int e, double f){
	this.bid= a;
	this.cname=b;
	this. roomtype=c;
	this.roomno=d;
	this.ndays=e;
	this.amount=f;
}

	public static void main(String[] args) {
		RoomBooking r1= new RoomBooking();
		r1.info();
		RoomBooking r2= new RoomBooking(2,"madhu","premium",303,4,60000);
       r2.info();
	}
void info() {
	System.out.println("booking id is:"+ bid);
	System.out.println("customer name is:"+ cname);
	System.out.println("room type is:"+ roomtype);
	System.out.println("number os days:"+ ndays);
	System.out.println("amount is:"+ amount);
	System.out.println("**********************************************************************************");
	
	
}
}
