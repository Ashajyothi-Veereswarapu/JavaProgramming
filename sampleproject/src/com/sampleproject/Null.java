package com.sampleproject;

public class Null {
	static int college_id=678657;
	static String college_name="rgukt";
	int marks;
String course_name;

	public static void main(String[] args) {
		Null s1= new Null();
		Null s2= null;
		System.out.println(s1.college_id);
		System.out.println(s1.college_name);
		s1.marks=20;
		s1.course_name="java";
		s2.marks=30;
		s2.course_name="python";
		System.out.println(s1.marks);
		System.out.println(s1.course_name);
		System.out.println(s2.college_id);
		System.out.println(s2.college_name);
		System.out.println(s2.marks);
		System.out.println(s2.course_name);
		

	

	}

}
