package exceptionhandling.approach4;

import java.util.Scanner;

public class Division {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//one try and catch block with infinite chances
		 Scanner sc = new Scanner(System.in);
			
			System.out.println("Enter the value of a");
			int a = sc.nextInt();
			System.out.println("Enter the value of b");
			int b = sc.nextInt();
			while(true)
			{
			   try
			   {
			   System.out.println(a/b);
			   break;
			   }
			   catch(ArithmeticException exception)
			   {
				System.out.println("please re-enter the valid input");
				b = sc.nextInt();
			   }

	}
	}
}


