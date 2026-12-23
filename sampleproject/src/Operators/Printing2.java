package Operators;
import java.util.Scanner;
public class Printing2 {

	public static void main(String[] args) {
		String a="Java123";
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your string");
		String b = sc.nextLine();
		if(a.equals(b)) {
			System.out.println("access granted");
		}
		else {
			System.out.println("access not granted");
		}
	}

}
