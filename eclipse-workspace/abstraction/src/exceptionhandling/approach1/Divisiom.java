package exceptionhandling.approach1;

import java.util.Scanner;

public class Divisiom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//there should be no abnormal dangerous behavior of dangerous statements
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the value of a");
		int a = sc.nextInt();
		System.out.println("Enter the value of b");
		int b = sc.nextInt();
		
		System.out.println(a/b);
		
		

	}

}
