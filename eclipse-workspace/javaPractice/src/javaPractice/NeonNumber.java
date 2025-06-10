package javaPractice;

import java.util.Scanner;

public class NeonNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int num = sc.nextInt();
		int sum = 0;
		int square = num*num;
		while(square!=0)
		{
			int ld = square%10;
			sum = sum+ld;
			square = square/10;
		}
		if(sum==num)
		{
			System.out.println("neon number");
		}
		else
		{
			System.out.println("not a neon number");
		}

	}

}
