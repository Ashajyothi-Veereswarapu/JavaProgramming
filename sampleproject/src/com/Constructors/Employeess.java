package com.Constructors;

public class Employeess {
 static int eid;
 String name;
 double salary;
 {
	 eid=eid+1;
	 System.out.println("eid :"+ eid);
 }
 Employeess(String a, double b){
	 name=a;
	 salary=b;
 }
 Employeess(Employeess e){
	 name=e.name;
	 salary = e.salary;
 }
	public static void main(String[] args) {
		Employeess e1 = new Employeess("asha",8000);
		e1.info();
		Employeess e2= new Employeess(e1);
		e2.info();

	}
void info() {
	System.out.println("name of employee is:"+ name);
	System.out.println("salary of employee is:" + salary);
}
}
