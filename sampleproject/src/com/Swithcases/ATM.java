package com.Swithcases;

import java.util.Scanner;

public class ATM {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("select your transaction type");
System.out.println("enter 1 for checkbalance");
System.out.println("enter 2 for withdraw");

System.out.println("enter  3 for deposit");
System.out.println("enter 4 for exit");
int num = sc.nextInt();
switch(num) {
case 1->System.out.println("welcome to ATM ,your balance is displayed below");
case 2 ->System.out.println("welcome to withdraw section please ,enter amount");
case 3->System.out.println("welcome to deposit section, please enter amount");
case 4-> System.out.println("thanks for visiting ATM");
default->System.out.println("invalid choice");
}


	}

}
