package com.ProofOfConcept;

import java.util.Scanner;

public class Matrimony {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Welcome to Matrimony");
		System.out.println("enter your name");
		String name= sc.next();
		System.out.println("Enter your age");
       int age=sc.nextInt();
       if (age>=21 && age<=30) {
    	   System.out.println(" Nice to meet you ,lets continue");
    	   System.out.println("enter your salary");
    	   double salary= sc.nextDouble();
    	   if(salary>=50000) {
    		   System.out.println("salary satisfied lets continue");
    		   System.out.println("enter your assets");
    		   double assets= sc.nextDouble();
    		   if (assets>=500000) {
    			   System.out.println("assests satisfied lets continue");
    			   System.out.println("is your education btech?");
    			   Boolean education =sc.nextBoolean();
    			   if(education==true) {
    				   System.out.println("education satisfied ,lets continue");
    				   System.out.println("are you government employee?");
    				   Boolean job = sc.nextBoolean();
    				   if(job==true) {
    					   System.out.println("thats nice,lets continue");
    					   System.out.println("do you have siblings?if yes enter the number of siblings");
    					   int sib = sc.nextInt();
    					   if(sib<=2) {
    						   System.out.println("ok for me ,lets continue ");
    						   System.out.println("enter your height");
    						   float height=sc.nextFloat();
    						   if(height>5&& height<=7) {
    							   System.out.println("nice,height satisfied");
    							   System.out.println("are you drinker");
    							   boolean d = sc.nextBoolean();
    							   if(d==false) {
    								   System.out.println("i liked lets continue ");
    								   System.out.println("are you smoker?");
    								   boolean s= sc.nextBoolean();
    								   if(s==false) {
    									   System.out.println("i liked to continue with you lets talk with our parents");
    								   }
    								   else {
    									   System.out.println("i am not intrested at smoking people");
    								   }
    							   }
    							   else {
    								   System.out.println("i am not intrested at drinking people");
    							   }
    						   }
    						   else {
    							   System.out.println("height not satisfied, sorry");
    						   }
    						   
    					   }
    					   else {
    						   System.out.println("not intrested with more siblings");
    					   }
    					   
    				   }
    				   else {
    					   System.out.println("government employee prefered");
    				   }
    			   }
    			   else {
    				   System.out.println("education not satisfied, sorry");
    			   }
    		   }
    		   else {
    			   System.out.println("assests not satisfied,sorry");
    		   }
    	   }
    	   else {
    		   System.out.println("salary not satisfied,sorry");
    	   }
       }
       else {
    	   System.out.println("Age not satisfied,sorry");
       }
	}

}
