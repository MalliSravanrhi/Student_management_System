package javaPractice;

import java.util.Scanner;
public class ReverseOfGivenNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int num = sc.nextInt();
		int rev = 0;
		while(num!=0)
		{
			int ld = num%10;
			rev = rev*10+ld;
			num = num/10;
		}
		System.out.println(rev);

	}

}
