package javaPractice;

import java.util.Scanner;

public class HarshadNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc  =new Scanner(System.in);
		System.out.println("enter anumber");
		int num = sc.nextInt();
		int temp = num;
		int sum = 0;
		while(temp!=0)
		{
			int ld  = temp%10;
			sum  =sum+ld;
			temp = temp/10;
		}
		if(num%sum==0)
		{
			System.out.println("harshad number");
		}
		else
		{
			System.out.println("not a harshad number");
		}
	}

}
