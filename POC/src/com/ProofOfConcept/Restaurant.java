package com.ProofOfConcept;

import java.util.Scanner;

public class Restaurant {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
double  totalbill =0;
double vegtotalbill=0;
double nonvegbill=0;
double ffoodbill=0;
double dbill=0;
double bevbill=0;
String yn;
do {
	 System.out.println("Select the category");
	 System.out.println("enter 1 for veg");
	 System.out.println("enter 2 for non veg");
	 System.out.println("enter 3 for Fast Food");
	 System.out.println("enter 4 for Desserst");
	 System.out.println("enter 5 for Beverages");
	 int cat=sc.nextInt();
switch(cat) {

case 1 ->{

	 
	do  {
		System.out.println("select veg  menu");
		System.out.println("enter 1 for vegBiryani");
		System.out.println("enter 2 for cashewBiryani");
		System.out.println("enter 3 for mushroom Biryani");
		System.out.println("enter 4 for panneer biryani");
		System.out.println("enter 5 for soya Biryani");
		System.out.println("enter 6 for corn Biryani");
	

		int vm=sc.nextInt();
	switch(vm) {
	case 1->{
		System.out.println("veg biryani : 500 ");
		double vbprice=500.00;
		vegtotalbill=vegtotalbill+vbprice;
	}
	case 2->{
		System.out.println("Cashew Biryani:600");
		double cbprice=600.00;
		vegtotalbill=vegtotalbill+cbprice;
	}
	case 3->{
		System.out.println("Mushroom Biryani:550");
		double mbprice=550.00;
		vegtotalbill=vegtotalbill+mbprice;
	
	}
	case 4->{
	System.out.println("Panner Biryani:750");
	double pbprice=750.00;
	vegtotalbill=vegtotalbill+pbprice;
}
	case 5->{
	System.out.println("Soya Biryani:400");
	double sbprice=400.00;
	vegtotalbill=vegtotalbill+sbprice;
}
	case 6->{
	System.out.println("Corn Biryani:650");
	double cbprice=650.00;
	vegtotalbill=vegtotalbill+cbprice;
}
	default->
		System.out.println("invalid veg  menu selected");
	}
	
	System.out.println("Do you want to continue with veg? click Y for yes and N for  No");
	yn=sc.next();
}while(yn.equalsIgnoreCase("y"));
	System.out.println(" veg Total Bill :" + vegtotalbill);
	totalbill=totalbill+vegtotalbill;
	System.out.println("TotalBill:"+ totalbill);


}
case 2 ->{
	 


	do {
	System.out.println("select non - veg  menu");
	System.out.println("enter 1 for Chicken Biryani");
	System.out.println("enter 2 for Fish Biryani");
	System.out.println("enter 3 for Mutton Biryani");
	System.out.println("enter 4 for Egg biryani");
	System.out.println("enter 5 for prawns Biryani");
	System.out.println("enter 6 for chicken Dum  Biryani");
	int nvg =sc.nextInt();
	switch(nvg) {
	case 1->{
		System.out.println(" Chicken Biryani: 500 ");
		double cbprice=500.00;
		nonvegbill=nonvegbill+cbprice;
	
	}
	case 2->{
		System.out.println(" Fish Biryani : 600 ");
		double fbprice=600.00;
		nonvegbill=nonvegbill+fbprice;
	
	}
	case 3->{
		System.out.println(" Mutton Biryani: 700 ");
		double mbprice=700.00;
		nonvegbill=nonvegbill+mbprice;
}
	case 4->{
	System.out.println(" Egg Biryani: 400 ");
	double ebprice=400.00;
	nonvegbill=nonvegbill+ebprice;
	}
	case 5->{
		System.out.println(" Prawns Biryani: 900 ");
		double pbprice=900.00;
		nonvegbill=nonvegbill+pbprice;
	}
	case 6->{
		System.out.println(" chicken Dum Biryani: 700 ");
		double cdbprice=700.00;
		nonvegbill=nonvegbill+cdbprice;
	}
default->System.out.println("invalid  non veg category");
}
	
	System.out.println("Non veg Bill:" + nonvegbill);
   System.out.println("do you want to continue with non veg? if yes enter y for yes and N for no");
   yn=sc.next();
}while(yn.equalsIgnoreCase("y"));
	System.out.println("Non veg Bill:" + nonvegbill);
	totalbill=totalbill+nonvegbill;
	System.out.println("totalbill:"+ totalbill);
}
case 3->{

	do {
	
	System.out.println("select Fast Food Menu");
	System.out.println("enter 1 for Noodles");
	System.out.println("enter 2 for pizza");
	System.out.println("enter 3 for Burger");
	System.out.println("enter 4 for  vegmomos");
	System.out.println("enter 5 for French-Fries");
	System.out.println("enter 6 for spring rolls");
	int ff=sc.nextInt();
switch(ff) {
case 1->{
	System.out.println(" Noodles: 120 ");
	double nprice=120.00;
	ffoodbill=ffoodbill+nprice;
}
case 2->{
	System.out.println(" pizza: 150");
	double pprice=150.00;
	ffoodbill=ffoodbill+pprice;
}
case 3->{
	System.out.println("Burger: 160");
	double bprice=160.00;
	ffoodbill=ffoodbill+bprice;
}
case 4->{
	System.out.println(" vegmomos: 90 ");
	double mprice=90.00;
	ffoodbill=ffoodbill+mprice;

}
case 5->{
	System.out.println("French Fries: 200");
	double fprice=200.00;
	ffoodbill=ffoodbill+fprice;

}
case 6->{
	System.out.println(" spring rolls : 250 ");
	double sprice=250.00;
	ffoodbill=ffoodbill+sprice;
}
default ->{
	System.out.println("invalid FastFood");
}
}
System.out.println("do you want to continue with Fast Food?if yes enter y,if no enter N");
yn=sc.next();
	}while(yn.equalsIgnoreCase("y"));
	System.out.println("Total Fast Food Bill:"+ ffoodbill);
	totalbill=totalbill+ffoodbill;
	System.out.println("TotalBill:"+totalbill);
}
case 4->{

	do {
	
	System.out.println("select desserts menu");
	System.out.println("enter 1 for IceCream");
	System.out.println("enter 2 for Faloda");
	System.out.println("enter 3 for GulabJamun");
	System.out.println("enter 4 for  cake ");
	System.out.println("enter 5 for Rasmalia");
	System.out.println("enter 6 for kheer");
	int des=sc.nextInt();
	switch(des) {
	case 1->{
		System.out.println("IceCream:80");
		double icprice=80;
		dbill=dbill+icprice;
	}
	case 2->{
		System.out.println("Faloda:90");
		double faprice=90;
		dbill=dbill+faprice;
	}
	case 3->{
		System.out.println("GulabJamun:60");
		double guprice=60;
		dbill=dbill+guprice;
	}
	case 4->{
		System.out.println("cake:180");
		double cakprice=180;
		dbill=dbill+cakprice;
	}
	case 5->{
		System.out.println("Rasmalia:120");
		double raprice=120;
		dbill=dbill+raprice;
	}
	case 6->{
		System.out.println("Kheer:100");
		double keeprice=100;
		dbill=dbill+keeprice;
	}
	default->{
		System.out.println("entered invalid dessert");
	}
	}
	System.out.println("Do you want to continue with desserts if yes enter y,if no enter N");
	yn=sc.next();
	}while(yn.equalsIgnoreCase("y"));
	System.out.println("Total Dessert Bill:"+ dbill);
	totalbill=totalbill+dbill;
	System.out.println("TotalBill: "+ totalbill);
}
case 5->{

	do {
	System.out.println("select Beverages Menu");
	System.out.println("enter 1 for Pepsi");
	System.out.println("enter 2 for coca-cola");
	System.out.println("enter 3 for sprite");
	System.out.println("enter 4 for  water");
	System.out.println("enter 5 for Badam milk");
	System.out.println("enter 6 for Thums up");
	int bev=sc.nextInt();
	switch(bev) {
	case 1->{
		System.out.println("Pepsi:40");
		double peprice=40;
		bevbill=peprice+bevbill;
	}
	case 2->{
		System.out.println("coca-cola:40");
		double cocprice=40;
		bevbill=cocprice+bevbill;
	}
	case 3->{
		System.out.println("sprite:40");
		double sprprice=40;
		bevbill=sprprice+bevbill;
	}
	case 4->{
		System.out.println("water:20");
		double waprice=20;
		bevbill=waprice+bevbill;
	}
	case 5->{
		System.out.println("Badam Milk:80");
		double baprice=80;
		bevbill=baprice+bevbill;
	}
	case 6->{
		System.out.println("Thumsup:40");
		double thumprice=40;
		bevbill=thumprice+bevbill;
	}
	default->{
		System.out.println("invalid bevarage");
	}
	}
System.out.println("do you want to continue with bevarage?if yes enter y if no enter N");
yn =sc.next();
}while(yn.equalsIgnoreCase("y"));
	System.out.println("Bevarage Bill:" + bevbill);
	totalbill=totalbill+bevbill;
	System.out.println("TotalBill" +totalbill);
}
default ->{
	System.out.println("invalid menu");
}
}
System.out.println("Do you want to continue with Category? enter y for yes and N for no");
yn=sc.next();
}while(yn.equalsIgnoreCase("y"));
System.out.println("\n========== FINAL INVOICE ==========");

System.out.println("Veg Bill       : " + vegtotalbill);
System.out.println("Non-Veg Bill   : " + nonvegbill);
System.out.println("Fast Food Bill : " + ffoodbill);
System.out.println("Desserts Bill  : " + dbill);
System.out.println("Beverages Bill : " + bevbill);

System.out.println("-----------------------------------");
System.out.println("Total Bill     : " + totalbill);
System.out.println("Totalbill:"+ totalbill);
System.out.println("Discount is 18%");
System.out.println("GST is 12%");
double a =totalbill*(18.0/100);
double b=totalbill*(12.0/100);
double c=(totalbill-a)+b;
System.out.println("discount amount is:" + a);
System.out.println("GST amount is:" + b);
System.out.println("Final amount:" + c);
System.out.println("*****************************ThankYou Visit Again*************************************");

	}
}

	



