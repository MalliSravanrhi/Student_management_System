package standard_programs;

import java.util.Scanner;

public class EvenOrOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int a = sc.nextInt();
		if(a%2==0)
		{
			System.out.println("the given nuber is even number");
		}
		else
		{
			System.out.println("the given number is odd number");
		}

	}

}
