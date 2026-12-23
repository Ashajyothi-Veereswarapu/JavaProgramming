package com.ConditionalStatements;

import java.util.Scanner;

public class PasswordCheck {

	public static void main(String[] args) {
		String username="admin";
		String password="java123";
		Scanner sc = new Scanner(System.in);
		System.out.println("enter username");
String uname=sc.next();
 System.out.println("enter password");
 String pswd=sc.next();
if(username.equals(uname)) {
	if(password.equals(pswd)){
		System.out.println("login is successful");
		}
	else {
		System.out.println("incorrect password");
	}
	
}
else {
	System.out.println("incorrect username");
}
	}

}
