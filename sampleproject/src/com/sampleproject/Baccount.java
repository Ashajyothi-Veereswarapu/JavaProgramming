package com.sampleproject;

public class Baccount {
String name;
int number;
double balance;
void deposit() {
	
	name="asha";
	balance=50000;
	number=87986875;
	System.out.println(name);
	System.out.println(balance);
	System.out.println(number);
}
	public static void main(String[] args) {
	Baccount b1 = new Baccount();
	b1.deposit();
	Baccount b2 = new Baccount();
b2.deposit();
	b2.name="jyothi";
	b2.balance=90000;
	b2.number=8797;
	System.out.println(b2.name);

	}

}
