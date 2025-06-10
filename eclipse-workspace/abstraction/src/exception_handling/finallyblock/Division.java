package exception_handling.finallyblock;

import java.util.Scanner;

public class Division {

	public static void main(String[] args) {
		
		//scenario1  :Exception  not occur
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
			catch(ArithmeticException exception)
			{
				System.out.println("exception is handled");
			}
			finally
			{
				System.out.println("Finally statements executed");
			}


	}

}
