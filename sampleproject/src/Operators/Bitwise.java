package Operators;
import java.util.Scanner;
public class Bitwise {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("enter value of a ");
		int a = sc.nextInt();
		System.out.println("enter value of b");
		int b= sc.nextInt();
		System.out.println(" the value of a is:" +  a);
		System.out.println("the value of b is:" + b);
		a=a^b;
		b=a^b;
		a=a^b;
		System.out.println("the value of a is:" + a);
        System.out.println("the value of b is :" + b);
	}

}
