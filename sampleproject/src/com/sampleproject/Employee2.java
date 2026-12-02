package com.sampleproject;

public class Employee2 {
	
		//1. Create three objects.
	  //2. Assign different employee details.
		//3. Change one employee's name.
		//4. Change static company name.
		//5. Print all employee details.
static String company_name="vcube";
static int company_id=545;
int emp_id;
String emp_name;
	public static void main(String[] args) {
		Employee2 e1 = new Employee2();
		Employee2 e2 = new Employee2();
		Employee2 e3 = new Employee2();
		e1.emp_id=12418;
		e1.emp_name="asha";
		e2.emp_id=12420;
		e2.emp_name="siri";
		e3.emp_id=12422;
		e3.emp_name="percy";
		e1.emp_name="jyothi";
		company_name="tcs";
		System.out.println(company_name);
		System.out.println(company_id);
		System.out.println(e1.emp_id);
		System.out.println(e1.emp_name);
		System.out.println(e2.emp_id);
	System.out.println(e2.emp_name);
System.out.println(e3.emp_id);
System.out.println(e3.emp_name);


		
		

	}

}
