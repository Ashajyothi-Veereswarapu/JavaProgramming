package com.sampleproject;
//WAP to print the AReas of below.
//Area of Triangle : 0.5 * base * height 
//Area of Rectangle : Length * breadth 
//Area of Square : Side & Side 
//Area of Of Circle : PI * r * r
import java.util.Scanner;
public class Areas {
Scanner sc = new Scanner(System.in);
	void main(String[] args) {
System.out.println("enter radius of your circle");
double r = sc.nextDouble();
double arc=circle(r);
System.out.println("area of your circle is:"+ arc);
System.out.println("enter base of your triangle");
	double base= sc.nextDouble();
	System.out.println("enter height of your triangle");
	double height= sc.nextDouble();
	double atri= triangle(base,height);
	System.out.println("area of triangle is:"+ atri);
	System.out.println("enter length of your rectangle");
	double len= sc.nextDouble();
	System.out.println("enter breadth of your rectangle");
	double bre= sc.nextDouble();
	double arec= rectangle(len,bre);
	System.out.println("area of your rectangle is"+ arec);
	System.out.println("enter side of your square");
	double side= sc.nextDouble();
	double arsq=square(side);
	System.out.println("area of your square is :"+arsq);
	System.out.println("enter side of a sqare");
	int a= sc.nextInt();
	double psquare= psquare(a);
	System.out.println("perimeter of squarr is:"+ psquare);
	System.out.println("enter the principle amount");
	double p= sc.nextDouble();
	System.out.println("enter the intrest");
	double i= sc.nextDouble();
	System.out.println("enter the time to pay the money");
    double t= sc.nextDouble();
double ptr=intrest(p,i,t);
System.out.println("simple intrest is:"+ ptr);
	}
double circle(double r) {
	return Math.PI* r* r;
}
double triangle(double a, double b) {
	return 0.5*a*b;
}
double rectangle(double a, double b) {
	return a*b;
}
double square(double a) {
	return a*a;
}
float psquare(int a) {
	return 4*a;
}
double intrest (double a, double b, double c) {
	return (a*b*c)/100;
}

}
