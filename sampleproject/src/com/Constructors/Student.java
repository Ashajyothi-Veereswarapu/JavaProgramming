package com.Constructors;

public class Student {
int sid;
String sname;
double smarks;
 Student(){
	 System.out.println("no arg constructor called");
	 sid= 122;
	 sname="asha";
	 smarks= 55;
 }
 Student(int a,String b , double c){
	this.sid = a;
	this.sname= b;
	this.smarks= c;
 }
	public static void main(String[] args) {
		System.out.println("main method started");
Student s1= new Student();
s1.sinfo();
Student s2=new Student();
s2.sid=123;
s2.sname="jyothi";
s2.smarks=500;
s2.sinfo();
Student s3= new Student (13,"ramya",99);
s3.sinfo();
System.out.println("main method ended");
	}
void sinfo() {
	System.out.println("student id is :"+ sid);
	System.out.println("studen name is:"+ sname);
	System.out.println("student marks are:"+ smarks);
	System.out.println("*****************************************************");
}
}
