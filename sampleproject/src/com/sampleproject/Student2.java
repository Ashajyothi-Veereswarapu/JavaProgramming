package com.sampleproject;

public class Student2 {
	// Tasks:
	//1. Create two objects.
// 	2. Assign different student IDs and names.
	// 3. Change college name using class name.
	// 4. Access static variables directly, using class name and object reference.
	// 5. Create local variables with the same names as static variables.
	static int college_id=8899;
	static String college_name="rgukt";
	int student_id;
	String student_name;
	public static void main(String[] args) {
	int marks=100;
     String  course_name="java full stack";
     Student2 s1= new Student2();
     Student2 s2= new Student2();
     Student2 s3=null;
     s1.student_id=3521614;
     s1.student_name="asha";
     s2.student_id=231356;
     s2.student_name="percy";
     Student2.college_name="iiit";
     int college_id=3426534;
     String college_name="vcube";
     System.out.println(s1.student_id);
     System.out.println(s1.student_name);
     System.out.println(s2.student_id);
     System.out.println(s2.student_name);
     // accessing static variables directly
     System.out.println(college_name);// here local variables data displayed
     System.out.println(college_id);
     // accessing static variables with class name
     System.out.println(Student2.college_name);
     System.out.println(Student2.college_id);
     // accessing static variables with object reference variable
     System.out.println(s1.college_name);
     System.out.println(s1.college_id);
     System.out.println(s3.college_name);
     System.out.println(marks);
     System.out.println(course_name);
     


     
     
     

	}

}
