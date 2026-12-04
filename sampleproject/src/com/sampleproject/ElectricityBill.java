package com.sampleproject;
import java.util.Scanner;
public class ElectricityBill {
Scanner sc= new Scanner(System.in);
 void main(String[] args) {
	String consumername= consumer();
	long consumernumber= consumernumber();
	double pr=pmeterreading();
	double cr=cmeterreadings();
double unitsconsumed=unitsconsumed(cr,pr);
// System.out.println("units consumed this month is:"+ unitsconsumed);
	double charge=charge();
	double totalbill= bill(unitsconsumed,charge);
	System.out.println("consumer name is:" + consumername);
	System.out.println("consumer number is:"+ consumernumber);
	System.out.println("prevoius readings:"+ pr);
	System.out.println("current readings:" + cr);
	System.out.println("consumed this month is :"+ unitsconsumed);
	System.out.println("your total current bill is:"+ totalbill);
 }
 String consumer() {
	 System.out.println("enter your name");
	 String name= sc.next();
	 return name;
 }
 long consumernumber() {
	 System.out.println("enter your mobile number");
	 long number= sc.nextLong();
	 return number;
 }
 double pmeterreading() {
	 System.out.println("enter previous meter readings");
	 return sc.nextDouble();
	 
 }
 double cmeterreadings() {
	 System.out.println("enter current meter readings");
	 return sc.nextDouble();
 }
 double charge() {
	 System.out.println("enter charge per unit");
	 return sc.nextDouble();
 }
  double unitsconsumed(double a, double b) {
	 if(a>b) {
		 return a-b;
	 }
	 else {
	  return -1;
	 }
  }
  double bill( double a, double b) {
	 return a*b;
  }
}
