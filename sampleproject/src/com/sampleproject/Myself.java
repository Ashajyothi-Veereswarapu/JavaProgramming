package com.sampleproject;
import java.util.Scanner;
import java.math.BigInteger;
import java.math.BigDecimal;
public class Myself {

	 void main(String[] args) {
		System.out.println("main method started");
		Scanner sc= new Scanner(System.in);
		System.out.println("enter your first name");
		String fname= sc.nextLine();
		System.out.println("enter your last name");
		String lastname= sc.nextLine();
	getfullname(fname,lastname);
	System.out.println("enter your father name");
	String faname=sc.nextLine();
	System.out.println("enter your mother name");
	String mname= sc.nextLine();
	parentdetails(faname,mname);
	System.out.println("enter your sister name");
	String sname = sc.nextLine();
	System.out.println("enter your brother name");
	String bname= sc.nextLine();
		siblingdetails(sname,bname);
		System.out.println("enter your village name");
		String vname=sc.next();
		System.out.println("enter pincode");
	int pincode= sc.nextInt();
	address(vname,pincode);
	sc.nextLine();
	System.out.println("enter your school name");
	String shname= sc.nextLine();
	System.out.println("enter school location");
	String location= sc.next();
	schooldetails(shname,location);
	System.out.println("enter your marks");
	int marks= sc.nextInt();
	System.out.println("enter your points");
	double points= sc.nextDouble();
	sscdetails(marks,points);
	System.out.println("enter college name ");
	String college= sc.next();
	System.out.println("enter your marks");
	int cmarks= sc.nextInt();
	System.out.println("enter your percentage");
	double cpoints= sc.nextDouble();
	interdetails(college,cmarks,cpoints);
	System.out.println("enter your graduation college");
	String bcollege= sc.next();
	System.out.println("enter your btech marks");
	int bmarks= sc.nextInt();
	System.out.println("enter your btech percentage");
	double bpercentage= sc.nextDouble();
	graduationdetails(bcollege,bmarks,bpercentage);
	System.out.println("enter your age");
	int age= sc.nextInt();
	System.out.println("enter your weight");
	double weight= sc.nextDouble();
	System.out.println("enter your height");
	double height= sc.nextDouble();
		age(age,weight,height);
		System.out.println("enter your gender");
		char gender=sc.next().charAt(0);
		gender(gender);
		System.out.println("enter your fav subject");
		String favsub=sc.next();
		favourite_subject(favsub);
		System.out.println("enter your fav color");
		String fcolor= sc.next();
		fav_color(fcolor);
		System.out.println("enter your frnd name");
		String frnd= sc.next();
		fav_friend(frnd);
		System.out.println("have you completed graduation");
		boolean status= sc.nextBoolean();
		isgraduate(status);
		System.out.println("are you fresher?");
		boolean fresher= sc.nextBoolean();
		fresher(fresher);
		System.out.println("enter your mobile number");
	long num= sc.nextLong();
	mobile(num);
	System.out.println("enter your aadhar number");
	BigInteger aadhaar = sc.nextBigInteger();
	aadhaar(aadhaar);
	System.out.println("enter your total marks");
	BigDecimal tom = sc.nextBigDecimal();
	total(tom);
	
	
	

	}
void getfullname(String fname,String lastname) {
	System.out.println("my fullname is:"+ fname);
	System.out.println("my last name is:"+ lastname);
}
void parentdetails(String fathername, String mothername) {
	System.out.println("my fathername is:" + fathername);
	System.out.println("my mother name is:"+ mothername);
}
void siblingdetails(String sisname,String broname) {
	System.out.println("my sister name is:"+ sisname);
	System.out.println("my brother name is:"+ broname);
}
void age(int age,double weight,double height) {
	System.out.println("my age is :"+ age);
	System.out.println("my weight is:"+ weight);
	System.out.println("my height is:"+ height);
	
}
void gender(char gender) {
	System.out.println("my gender is:"+ gender);
}
void address(String village,int pincode) {
	System.out.println("my village is :"+ village);
	System.out.println("pincode is:"+ pincode);
}
void schooldetails(String shname, String Location ) {
	System.out.println("my school name is:" + shname);
	System.out.println("location is:"+ Location);
}
void sscdetails(int marks,double points) {
	System.out.println("marks :" + marks);
	System.out.println("points"+ points);
}
void interdetails(String college, int marks,double percentage) {
	System.out.println("college name is:"+ college);
	System.out.println("marks:"+ marks);
	System.out.println("percentage is :"+ percentage);
}
void graduationdetails(String college, int marks, double percentage) {
	System.out.println("btech college is:" + college);
	System.out.println("btech marks:" + marks);
	System.out.println("btech percentage:" + percentage);
}
void favourite_subject(String favname) {
	System.out.println("my favourite subject is:" + favname);
}
void fav_color(String color) {
	System.out.println("my favourite color is"+ color);
}
void fav_friend(String frnd) {
	System.out.println("my fav friend is:"+ frnd);
}
void isgraduate(boolean status) {
	System.out.println("graduation" +status);
}
void fresher(boolean status) {
	System.out.println("fresher status"+ status);
}
void mobile(long num) {
	System.out.println("my number is :" + num);
}
void aadhaar(BigInteger anum) {
	System.out.println("my aadhar number is"+ anum);
}
void total(BigDecimal tm ) {
	System.out.println("total is :"+ tm);
}
}
