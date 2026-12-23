package com.Swithcases;

import java.util.Scanner;

public class StatusCodes {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the status code number");
       int code =sc.nextInt();
       switch(code) {
       case 200 ->System.out.println("ok,Request Successful");
       case 201 -> System.out.println("Created,new resource created");
       case 202 ->System.out.println("Accepted,Request Accepted");
       case 204->System.out.println("No content");
       case 400 -> System.out.println("Bad request");
       case 401 ->System.out.println("unquthorized");
       case 403 ->System.out.println("Forbidden");
       case 404 ->System.out.println("Not found");
       case 405 -> System.out.println("method not allowed");
       case 408 -> System.out.println("request timeout");
       case 409 -> System.out.println("conflict");
       default-> System.out.println("invalid number in my app ");
       
       }
	

}

}