package com.Swithcases;

import java.util.Scanner;

public class MiniTrainReservation {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("welcome to IRCTC");
		System.out.println("Enter 1 for express");
		System.out.println("enter 2 for superfast Express");
		System.out.println("enter 3 for Rajdhani express");
     int train = sc.nextInt();
     
     int trainprice=0;
     int seatprice=0;
     int mealprice=0;
     
     switch(train) {
     case 1 ->{
    	 System.out.println("selected express");
    	 trainprice=200;
     }
     case 2->{
    	 System.out.println("selected superfast express");
    	 trainprice=300;
     }
     case 3->{
    	 System.out.println("selected rajdhani train");
    	 trainprice=500;
     }
     default-> System.out.println("invalid train in my app");
     }
     
     System.out.println("enter 1 for sleeper");
     System.out.println("enter 2 for AC 3 tier");
     System.out.println("enter 3 for AC 2 tier");
     System.out.println("enter 4 for AC first class");
     int seat = sc.nextInt();
     switch(seat) {
     case 1-> {
    	 System.out.println("selected sleeper");
    	 seatprice=200;
     }
     case 2 ->{
    	 System.out.println("selected AC 3 tier");
    	 seatprice=300;
     }
     case 3 ->{
    	 System.out.println("selected AC 2 tier");
    	 seatprice=500;
     }
     case 4 ->{
    	 System.out.println("selected AC first class");
    	 seatprice=800;
     }
     default->System.out.println("invalid seat type");
     }
     
     System.out.println("enter 1 for meal of non veg");
     System.out.println("enter 2 for meal of veg");
     int meal = sc.nextInt();
     switch(meal) {
     case 1->{
    	 System.out.println("selected non veg");
    	 mealprice=250;
     }
     case 2->{
    	 System.out.println("selected veg");
    	 mealprice=150;
     }
     default->System.out.println("enter invalid meal number");
     }
     
     System.out.println("price of train is:" + trainprice);
     
	    System.out.println("price of seat  is:" + seatprice);
	     System.out.println("price of meal is:" + mealprice);
double totalamount=trainprice+seatprice+mealprice;
    System.out.println("Final ticket amount is:" + totalamount);
	
	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}