package javaPractice;

import java.util.Scanner;

public class DuckNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int num = sc.nextInt();
		int product = 1;
		while(num!=0)
		{
			int ld = num%10;
			product = product*ld;
			num = num/10;
			
		}
		if(product==0)
		{
			System.out.println("duck number");
		}
		else
		{
			System.out.println("not a duck number");
		}

	}

}
