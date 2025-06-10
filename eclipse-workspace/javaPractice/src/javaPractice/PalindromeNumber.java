package javaPractice;

import java.util.Scanner;

public class PalindromeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int num = sc.nextInt();
		int rev = 0;
		int temp = num;
		while(temp!=0)
		{
			int ld = temp%10;
			rev = rev*10+ld;
			temp = temp/10;
		}
		if(rev==num)
		{
			System.out.println("palindrome number");
		}
		else
		{
			System.out.println("not a palindrome number");
		}

	}

}
