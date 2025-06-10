package javaPractice;

import java.util.Scanner;

public class HCF {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter first number");
		int n1= sc.nextInt();
		System.out.println("enter second number");
		int n2 = sc.nextInt();
		int hcf = 0;
		for(int i = 1;(i<=n1)&&(i<=n2);i++)
		{
			if((n1%i==0)&&(n2%i==0))
			{
				hcf = i;
			}
		}
		System.out.println(hcf);

	}

}
