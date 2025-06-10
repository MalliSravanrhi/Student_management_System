package exceptionhandling.siobeapproach2;

import java.util.Scanner;

public class SIOBE {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("main starts");
		System.out.println("Enter the String");
		String st = sc.next();
		System.out.println("enter the index value");
		int index = sc.nextInt();
		try
		{
			System.out.println("the character at index" + index +" is "+ st.charAt(index));
		}
		catch(StringIndexOutOfBoundsException exception)
		{
			System.out.println("index value is not present in range please  re-entered the valid index value");
			
			index = sc.nextInt();
			System.out.println("the character at index" + index +" is "+ st.charAt(index));
			
		}
		
	

	}

}
