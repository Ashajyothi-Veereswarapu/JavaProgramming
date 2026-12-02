package com.sampleproject;

class College{
	  static String college_name="RGUKT";
}

public class PractiseMethods {
int student_id;
String student_name;
	public static void main(String[] args) {
		PractiseMethods  s1 = new PractiseMethods();
		PractiseMethods  s2 = new PractiseMethods();
		String college_name="vcube";
		s1.student_id=23242;
		s1.student_name="asha";
		s2.student_id=376582;
		s2.student_name="percy";
		// Accessing student details with object creation, because data is instance;
         System.out.println(s1.student_id);
		System.out.println(s1.student_name);
		System.out.println(s2.student_id);
		System.out.println(s2.student_name);
		// changing the value of instance variable and accessing 
		s1.student_name="siri";
       System.out.println(s1.student_name);
       // printing local variable college name and static variable college name;
       System.out.println(college_name);
       System.out.println(College.college_name);




	}
}

