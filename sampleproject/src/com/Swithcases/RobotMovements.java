package com.Swithcases;

import java.util.Scanner;

public class RobotMovements {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter batter level");
		int battery = sc.nextInt();
		if(battery>=20) {
			System.out.println("select robot movement");
			System.out.println("select 1 for move forward");
			System.out.println("select 2 for move backward");
			System.out.println("select 3 for turn left");
			System.out.println("select 4 for turn right");
         int move=sc.nextInt();
         switch(move) {
         case 1-> System.out.println("Robot is moving forward");
         case 2->System.out.println("robot is moving backward");
         case 3->System.out.println("robot is turning left");
         case 4->System.out.println("robot is turning right");
         default->System.out.println("invalid movement");
         
         }


		}
		else {
			System.out.println("battery is low please recharge the robot");
		}

	}

}
