package com.ConditionalStatements;

import java.util.Scanner;

public class OTPCheck {
// 50. Login system: username correct ayithe password check cheyyi;
	// password correct ayithe OTP check cheyyi.
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
String username="admin";
int password=1234;
int otp=2341;
System.out.println("enter username");
String uname=sc.next();
System.out.println("enter password");
int pwd= sc.nextInt();
System.out.println("enter otp");
int OTP=sc.nextInt();
if(username.equals(uname)) {
	if(pwd==password) {
		if(otp==OTP) {
			System.out.println("login successful");
		}
		else {
			System.out.println("invalid otp");
		}
	
	}
	else {
		System.out.println("invalid password");
	}
}
else {
	System.out.println("invalid username");
}
	}

}
