package com.Constructors;

public class Employees {
   static int eid;
 String ename;
 double salary;
 //static int counter=0;
 Employees(String b,double c){
	 eid=eid+1;
	 ename=b;
	 salary=c;
	 
 }
 Employees(Employees e,String name){
      eid=e.eid;
	 ename=name;
	 salary=e.salary;
 }
	public static void main(String[] args) {
		Employees e1= new Employees("Asha",20000);
		e1.info();
  Employees e2 = new Employees(e1,"percy") ;
  e2.info();
  Employees e3= new Employees("Sandhya",30000);
  e3.info();
  Employees e4=new Employees(e3,"siri");
  e4.info();
	
	}
	
void info() {
	System.out.println("employee id is:"+ eid);
	System.out.println("employee name is:"+ ename);
	System.out.println("salary of employee is:"+ salary);
}
}
