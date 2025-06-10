package exceptionhandling.approach5;

import java.util.Scanner;

public class Division {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//only one try and catch with limited solutions
		Scanner sc = new Scanner(System.in);
		int chance = 3;
		System.out.println("Enter the value of a");
		int a = sc.nextInt();
		System.out.println("remaining chances left: "+chance);
		System.out.println("Enter the value of b");
		int b = sc.nextInt();
		while(true)//while(chance>=0)
		{
		   try
		   {
		   System.out.println(a/b);
		   break;
		   }
		   catch(ArithmeticException exception)
		   {
			chance--;
			if(chance==0)
			{
				
				System.out.println("your card is blocked");
				System.out.println("please contact your bank");
				break;
			}
			
		   }
		   System.out.println("please re-enter valid input");
		   System.out.println("remaining chances left: "+chance);
		   b = sc.nextInt();

}

	}

}
