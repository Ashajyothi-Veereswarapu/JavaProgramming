package com.Swithcases;

import java.util.Scanner;

public class GameController {
	//Game Controller
	//User keyboard lo ఒక character enter చేస్తాడు.
	//- W → Move Up
//	- A → Move Left
	//- S → Move Down
	//- D → Move Right
	//- Other character → Invalid Button
	public static void main(String[] args) {
		System.out.println("enter your button");
		System.out.println("W ,A,S,D,");
	
		Scanner sc =new Scanner(System.in);
		char button = sc.next().charAt(0);

		switch(button) {
		case 'W':
			System.out.println("move up");
			break;
		case'A':
			System.out.println("Move Down");
			break;
		case 'S':
			System.out.println("Move Right");
			break;
		default:
			System.out.println("Invalid Button");
			
		}

	}

}
