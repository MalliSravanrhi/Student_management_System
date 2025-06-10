package demo_pack2;

import java.util.Scanner;

public class Division1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("main starts");
		System.out.println("Enter the value of a");
		int a = sc.nextInt();
		System.out.println("Enter the value of b");
		int b = sc.nextInt();
		try
		{
		System.out.println(a/b);
		}
		catch(ArithmeticException exception)
		{
			System.out.println("Exception is handled..");
		}
		System.out.println("main ends");

	}

}
