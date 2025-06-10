package exceptionhandling.siobeapproach4;

import java.util.Scanner;

public class SIOBE {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String");
		String st = sc.next();
		System.out.println("enter the index value");
		int index = sc.nextInt();
		while(true)
		{
			try
			{
				System.out.println("the character at index" + index +" is "+ st.charAt(index));
				break;
			}
			catch(StringIndexOutOfBoundsException exception)
			{
				System.out.println("index value is not present in range please  re-entered the valid index value");
				
				index = sc.nextInt();
			}
		}


	}

}
