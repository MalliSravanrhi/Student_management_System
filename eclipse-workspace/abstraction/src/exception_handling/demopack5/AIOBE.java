package exception_handling.demopack5;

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
		 System.out.println(arr[index]);

	}

}
