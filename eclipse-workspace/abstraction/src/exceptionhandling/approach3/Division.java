package exceptionhandling.approach3;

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
			catch(ArithmeticException exception1)
			{
				System.out.println("please re-enter the valid input");
				 b = sc.nextInt();
				try
				{
				System.out.println(a/b);
				}
				catch(ArithmeticException exception2)
				{
					System.out.println("please re-enter the valid input");
					 b = sc.nextInt();
					
					try
					{
					System.out.println(a/b);
					}
					catch(ArithmeticException exception3)
					{
						System.out.println("please re-enter the valid input");
						b = sc.nextInt();
						
						try
						{
						System.out.println(a/b);
						}
						catch(ArithmeticException exception4)
						{
							System.out.println("please re-enter the valid input");
							b = sc.nextInt();
							
							try
							{
							System.out.println(a/b);
							}
							catch(ArithmeticException exception5)
							{
								System.out.println("please re-enter the valid input");
								b = sc.nextInt();
								System.out.println(a/b);
							}
						}
					}
				}
			}

	}

}
