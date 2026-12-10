package com.Constructors;

public class Employee {
int eid;
String ename;
double esal;
int eage;
Employee(){
	System.out.println("no arg constructor called");
	eid = 5244;
	ename= "Asha";
	esal = 50000;
	eage= 25;
}
Employee(int eid, String ename, double esal,int eage){
	System.out.println("parametrized constructor called");
	this.eid= eid;
	this.ename= ename;
	this.esal= esal;
	this.eage= eage;
}
	public static void main(String[] args) {
		System.out.println("main method started");
Employee e1= new Employee();
e1.employeeinfo();
Employee e2= new Employee(5233,"ramya",10000,25);
e2.employeeinfo();
	}

	void employeeinfo() {
		System.out.println("employee id is :"+ eid);
		System.out.println("employee name is:"+ ename);
		System.out.println("employee salary is:"+ esal);
		System.out.println("employee age is:"+ eage);
		System.out.println("************************************************************************************************");
	}
}
