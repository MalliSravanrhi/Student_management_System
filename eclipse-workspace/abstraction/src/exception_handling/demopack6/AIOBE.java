package exception_handling.demopack6;

import java.util.Scanner;


public class AIOBE {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);

		System.out.println("enter the size of array");
		int size = sc.nextInt();
		int [] arr = new int[size];
		System.out.println("enter the index value");
		int index = sc.nextInt();
		try {
		 System.out.println(arr[index]);
		}
		catch(ArrayIndexOutOfBoundsException exception)
		{
			System.out.println("index value is not present please check the entered index value");
		}

	}

}
