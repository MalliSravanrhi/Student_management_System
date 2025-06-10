package javaPractice;

import java.util.Scanner;

public class StrongnNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("ente a number");
		int num = sc.nextInt();
		int temp  = num;
		int sum = 0;
		while(temp!=0)
		{
			int ld = temp%10;
			int product  =1;
			for(int i=1;i<=ld;i++)
			{
				product  =product*i;
			}
			sum = sum+product;
			temp = temp/10;
		}
		if(sum==num)
		{
			System.out.println("strong number");
		}
		else {
			System.out.println("not a strong number");
		}

	}

}
