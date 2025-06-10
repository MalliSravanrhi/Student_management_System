package exception_handling.demopack4;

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
			System.out.println("index value is not present please check the entered index value");
			
		}
		System.out.println("maion ends");
		
		

	}

}
