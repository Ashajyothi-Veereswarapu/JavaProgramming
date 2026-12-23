package com.Swithcases;

import java.util.Scanner;

public class MovieBooking {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
 System.out.println("welcome to movie booking");
 System.out.println("select the movie");
 System.out.println("enter 1 for pushpa2");
 System.out.println("enter 2 for salaar");
 System.out.println("enter 3 for hanuman");
 System.out.println("enter 4  for kalki");
 int num = sc.nextInt();
 int movieprice=0;
 int seatprice=0;
		 
 switch(num){
 case 1->{System.out.println("movie name: pushpa2");
 movieprice=200;
 }
 case 2->{
	 System.out.println("movie name: salar");
	 movieprice=250;
 }
 case 3 ->{
	 System.out.println("movie name: hanuman");
	 movieprice=210;
 }
 case 4->{
	 System.out.println("movie name: kalki");
	 movieprice=200;
 }
 default->System.out.println("invalid selection");
 }
 System.out.println("select seat type");
 System.out.println("1 for gold");
 System.out.println("2 for silver");
 System.out.println("3 for platinum");
 System.out.println("4 for precliner");
 int seat =sc.nextInt();
 switch(seat) {
        case 1-> {
	 System.out.println("seat:Golden");
	 seatprice=150;
 }
 case 2->{
	 System.out.println("seat : silver");
seatprice=100;
 }
 case 3 ->{
	 System.out.println("seat : platinum");
	 seatprice=200;

 }
 case 4 ->{
	 System.out.println("seat:precliner");
seatprice=300;
 }
 default->System.out.println("invalid seat");
 }
 System.out.println("enter number of tickets");
 int tickets = sc.nextInt();
 System.out.println("Movie price:" + movieprice);
 System.out.println("seat price:" + seatprice);
 System.out.println("number of tickets:" +  tickets );
  int totalamount=( movieprice+seatprice)* tickets;
  System.out.println("total amount :" + totalamount);
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 

	}

}
