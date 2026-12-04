package com.sampleproject;

public class MethodsLab {
int mobile_price= 15000;
long bank_balance= 500000000L;
float  GST_percentage = 18.5F;
double discount_percentage= 12.5;
double GST_Amount=( mobile_price*GST_percentage)/100;
double discount_amount=( mobile_price*discount_percentage)/100;
double final_amount = mobile_price+GST_Amount-discount_amount;

	 void main(String[] args) {
	
System.out.println(GST_Amount);
System.out.println(discount_amount);
System.out.println(final_amount);
	}

}
