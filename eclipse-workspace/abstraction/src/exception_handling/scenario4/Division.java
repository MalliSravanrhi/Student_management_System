package exception_handling.scenario4;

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
		int arr[] = {1};
		System.out.println(arr[10]);

	}
	catch(ArithmeticException exception)
	{
		System.out.println("AE is handled");
	}
	catch(NullPointerException exception)
	{
		System.out.println("NPE is handled");
	}
	catch(StringIndexOutOfBoundsException exception)
	{
		System.out.println("SIOBE is handled");

	}
	catch(Exception exception)
	{
		System.out.println(" parent class is executed");
	
	}
  }
	

}
