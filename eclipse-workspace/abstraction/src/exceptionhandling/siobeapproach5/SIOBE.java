package exceptionhandling.siobeapproach5;

import java.util.Scanner;

public class SIOBE {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int chance = 3;
		System.out.println("Enter the String");
		String st = sc.next();
		System.out.println("enter the index value");
		int index = sc.nextInt();
		while(true)//while(chance>=0)
		{
		   try
		   {
			  System.out.println("the character at index" + index +" is "+ st.charAt(index));
		      break;
		   }
		   catch(StringIndexOutOfBoundsException exception)
		   {
			chance--;
			if(chance==0)
			{
				
				System.out.println("your card is blocked");
				System.out.println("please contact your bank");
				break;
			}
			
		   }
		   System.out.println("please re-enter valid index");
		   System.out.println("remaining chances left: "+chance);
		   index = sc.nextInt();
		   

	}
	}

}
