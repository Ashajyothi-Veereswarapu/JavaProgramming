package com.sampleproject;

public class ArithmeticOperations {
	static int Total_Amount= 100;
	static int pencilcost=7;

	public static void main(String[] args) {
		System.out.println("pencils can purchase :" + Total_Amount/pencilcost);// quotient
        System.out.println("remaining balance :"+ Total_Amount%pencilcost);// remainder
       
	}

}
