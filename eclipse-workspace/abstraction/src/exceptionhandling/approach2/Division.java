package exceptionhandling.approach2;

import java.util.Scanner;

public class Division {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//only one try and catch block with one extra chance
        
			
		

	 Scanner sc = new Scanner(System.in);
			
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
				System.out.println("please re-enter the valid input");
				int b1 = sc.nextInt();
				System.out.println(a/b1);
			}

	}

}
