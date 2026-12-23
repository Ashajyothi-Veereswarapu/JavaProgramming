package com.sampleproject;
import java.math.BigInteger;
import java.math.BigDecimal;

public class Fundmentals {
	String name;
	public static void main(String[] args) {
	String s1= "java";
	String s2="programming";
	System.out.println(s1+s2);// concatination
	String s3= new String("java");
	String s4= "100";
	System.out.println(s3+s4);
	String s5= "20000";
	String s6= "3000";
	System.out.println(s5+s6);
	int s7= 5000;
	int s8=6000;
	String s9="java";
	System.out.println(s7+s8);
	System.out.println(s5+s7+s8);
	System.out.println(s7+s8+s5);
	System.out.println(s1.length());// gives the length of string
	// System.out.println(s7.length());//Cannot invoke length() on the primitive type int
System.out.println(s2.charAt(5));// prints the letter at 5th index starts from 0, from left to right;
System.out.println(s6.charAt(2));
System.out.println(s1. equals( s3));// it compares the values and gives boolean values;
System.out.println(s6==s5); // compares the reference of the objects
System.out.println(s1);
System.out.println(s9==s1);

// string buffers: it is to store and modify values, it is mutable
StringBuffer b1= new StringBuffer("-34252524545455555555555.542524554555555555555555555555555555555555555");
System.out.println(b1);
StringBuffer b2= new StringBuffer("hello");
b2.append("world");
System.out.println(b2);// actual content changes from hello to hello world
b2.insert(4, "friend");
System.out.println(b2);// inserts word friend at index 2;
b2.delete(4,11);//from index to index 10 characters will remove;
System.out.println(b2);
b2.reverse();
System.out.println(b2);
b2.replace(4, 10, "developer");
System.out.println(b2);
BigInteger t1= new BigInteger("2076874614410");
BigInteger t2= new BigInteger("30767218641456117846740");
System.out.println(t1);
System.err.println(t1.add(t2));
BigInteger t3= new BigInteger("2000");
BigInteger t4= new BigInteger("4000");
System.out.println(t4.subtract(t3));
System.out.println(t3.multiply(t4));
System.out.println(t4.divide( new BigInteger("2")));
System.out.println(t4.remainder(t3));
System.out.println(t3. compareTo(t4));// it gives -1 if left value is lower than right valu, 1 if left greater than right, o if both are equal
BigDecimal t6= new BigDecimal("300.00");
System.out.println(t6);
BigDecimal t7= new BigDecimal("600.00");
System.out.println(t6.divide( new BigDecimal("2")));
 Fundmentals f1= new Fundmentals();
f1.name="python";
System.out.println(f1.name);







			

	}

}
