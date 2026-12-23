package Operators;
import java.util.Scanner;
public class EvenOdd {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value of a");
	int a=sc.nextInt();
	if((a&1)==0) {
		System.out.println( a+ " is even number");
	}
	else {
		System.out.println( a+ "is odd number");
	}

	}

}
