package com.sampleproject;
import java.util.Scanner;
public class BtechMarks {
	Scanner sc = new Scanner(System.in);

	void main(String[] args) {
		double sem1= sem1();
		double sem2 = sem2();
		double sem3 = sem3();
		double sem4 = sem4();
		double sem5= sem5();
		double sem6= sem6();
		double sem7= sem7();
		double sem8= sem8();
		double totalmarks=sem1+sem2+sem3+sem4+sem5+sem6+sem7+sem8;
		System.out.println("total btech marks is :" + totalmarks);
		double percentage = (totalmarks/4800)* 100;
		System.out.println("percentage is:"+ percentage);
	
	}
	double sem1() {
		System.out.println("enter your sem1 marks");
		double sem1= sc.nextDouble();
		return sem1;
	}
	double sem2() {
		System.out.println("enter your sem2 marks");
		double sem2 = sc.nextDouble();
		return sem2;
	}
	double sem3() {
		System.out.println("enter your sem3 marks");
		double sem3= sc.nextDouble();
		return sem3;
	}
	double sem4() {
		System.out.println("enter your sem4 marks");
		double sem4= sc.nextDouble();
		return sem4;
	}
	double sem5() {
		System.out.println("enter your sem5 marks");
		double sem5= sc.nextDouble();
		return sem5;
	}
	double sem6() {
		System.out.println("enter your sem6 marks");
		double sem6 = sc.nextDouble();
		return sem6;
	}
	double sem7(){
		System.out.println("enter your sem7 marks");
		return sc.nextDouble();
	}
	double sem8() {
		System.out.println("enter your sem8 marks");
		return sc.nextDouble();
	}

}
