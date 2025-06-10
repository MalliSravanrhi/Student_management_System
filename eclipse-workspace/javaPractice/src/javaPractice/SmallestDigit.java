package javaPractice;

import java.util.Scanner;

public class SmallestDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");	
		int num = sc.nextInt();
		int Smallest = 9;
		while(num!=0)
		{
			int ld = num%10;
			if(ld<Smallest)
			{
				Smallest = ld;
			}
			num = num/10;
		}
		System.out.println(Smallest);

	}

}
