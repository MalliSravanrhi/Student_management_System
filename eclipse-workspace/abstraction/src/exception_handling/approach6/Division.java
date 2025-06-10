package exception_handling.approach6;

import java.util.Scanner;

public class Division {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int chance = 3;
		System.out.println("Enter the value of a");
		int a = sc.nextInt();
		System.out.println("remaining chances left: "+chance);
		System.out.println("Enter the value of b");
		int b = sc.nextInt();
		for(int i = 1;i<=5;i++)
		{
			System.out.println("welcome to java library");
			try {
				Thread.sleep(300);
				if(chance==0)
			}
		}
		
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
				
				Thread.sleep(3000);
				
			}
			
		   }
		   System.out.println("please re-enter valid input");
		   
		   b = sc.nextInt();

}


	}

}
