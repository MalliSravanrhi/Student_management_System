package com.userdefinedException2;
import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a  student name");
		String name = sc.nextLine();
		System.out.println("Enter the mobile number");
		long mobilenumber = sc.nextLong();
		System.out.println("Enter the batch code");
		String batchcode = sc.next();
		System.out.println("Enter the mockrating");
		int mockrating = sc.nextInt();
		if(mockrating =='*')
		{
			System.out.println("Excellent in mockrating.....");
		}
		else if(mockrating =='1')
		{
			System.out.println("Good in mockrating.....");
		}
		else if(mockrating =='2')
		{
			System.out.println("Avarage in mockrating.....");
		}
		else
		{
		try
		{	
			throw new MockNotClearException();  
		}
		catch(MockNotClearException e)
		{
			System.out.println(e);
         
           }
		}
	}
}

	

