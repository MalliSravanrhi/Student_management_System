package exceptionhandling.finallyblockscenario2;

import java.util.Scanner;

public class Division {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
			
			System.out.println("Enter the value of a");
			int a = sc.nextInt();
			System.out.println("Enter the value of b");
			int b = sc.nextInt();
			try
			{
			System.out.println(a/b);
			}
			catch(NullPointerException exception)
			{
				System.out.println("exception is handled");
			}
			finally
			{
				System.out.println("Finally statements executed");
			}

	}

}
