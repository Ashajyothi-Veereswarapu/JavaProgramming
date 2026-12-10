package com.Constructors;

public class BankAccount {
long Account_number;
String Account_holder_name;
double balance;
BankAccount(){
	System.out.println("no arg constructor called ");
	Account_number=524467676767L;
	Account_holder_name="Asha";
	balance= 50000;
}
BankAccount(long a, String b, double c){
	System.out.println("parametrized constructor called");
	this.Account_number=a;
	this.Account_holder_name=b;
	this.balance=c;
}
	public static void main(String[] args) {
	System.out.println("main method started");
	System.out.println("*******************************************************************");
	BankAccount b1= new BankAccount();
	b1.binfo();
	BankAccount b2= new BankAccount(645337378L,"madhu",55000);
b2.binfo();
System.out.println("main method ended");
	}
void binfo() {
	System.out.println("bank account number is:"+ Account_number);
	System.out.println("Account holder name is:"+ Account_holder_name);
	System.out.println("bank balance is:"+ balance);
	System.out.println("***************************************************************************************");
}
}
