package javaPractice;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int num = sc.nextInt();
		int temp = num;
		int count = 0;
		while(temp!=0)
		{
			count++;
			temp = temp/10;
		}
		int sum = 0;
		temp = num;
		while(temp!=0)
		{
			int ld = temp%10;
			int exp = 1;
			for(int i = 1;i<=count;i++)
			{
				exp = exp*ld;
			}
			sum = sum+exp;
			temp =temp/10;
		}
		if(sum==num)
		{
			System.out.println("armstrong number");
		}
		else
		{
			System.out.println("not a armstrong number");
		}
		
		

	}

}
