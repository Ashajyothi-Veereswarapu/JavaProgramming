package com.Swithcases;

import java.util.Scanner;

public class WashingMachine {
	//Mode Number	Washing Mode	Duration
//	1	Quick Wash	15 minutes
	//2	Cotton	45 minutes
	//3	Wool	30 minutes
//	4	Dry Only	20 minutes
	//Other	Invalid Mode	—
	
	
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
System.out.println("enter 1 for quick wash");
System.out.println("enter 2 for quick wash");
System.out.println("enter 3 for quick wash");
System.out.println("enter 4 for quick wash");

int num = sc.nextInt();
switch(num) {
case 1-> {
	System.out.println("Quick Wash");
	System.out.println("15 minutes");
}
case 2 -> {
	System.out.println("Cotton");
	System.out.println("45 minutes");
}
case 3 ->{
	System.out.println("wool");
	System.out.println("30 minutes");
}
case 4->{
	System.out.println("Dry");
	System.out.println("only 20  minutes");
}
default->System.out.println("invalid mode");
}
	}

}
