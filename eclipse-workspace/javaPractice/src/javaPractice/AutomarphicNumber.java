package javaPractice;

import java.util.Scanner;

public class AutomarphicNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		System.out.println("enter a number");
		int num = sc.nextInt();
		int Square = num*num;
		boolean isAutomarphic = true;
		while(num!=0 && Square!=0)
		{
			int ld1 = num%10;
			int ld2 = Square%10;
			if(ld1!=ld2)
			{
				isAutomarphic = false;
				break;
			}
			num = num/10;
			Square = Square/10;
		}
		if(isAutomarphic==true)
		{
			System.out.println("given number is automarphic number");
		}
		else
		{
			System.out.println("given number is not a automarphic number");
		}

	}

}
