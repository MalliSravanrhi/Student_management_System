package javaPractice;

import java.util.Scanner;
public class TwistedPrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int num = sc.nextInt();
		int count = 0;
		for(int i = 1;i<=num;i++)
		{
			if(num%i==0)
			{
				count++;
			}
		}
		int rev = 0;
		while(num!=0)
		{
			int ld = num%10;
			rev = rev*10+ld;
			num = num/10;
		}
		count = 0;
		for(int i=1;i<=rev;i++)
		{
			if(rev%i==0)
			{
				count++;
			}
		}
		if(count==2)
		{
			System.out.println("twisted prime number");
		}
		else
		{
			System.out.println("not a twisted prime number");
		}
		

	}

}
