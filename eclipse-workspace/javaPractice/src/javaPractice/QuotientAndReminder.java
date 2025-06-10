package javaPractice;

import java.util.Scanner;

public class QuotientAndReminder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number");
		int num = sc.nextInt();
		System.out.println("enter the divisor");
		int divisor = sc.nextInt();
		System.out.println("Quotient is :"+(num/divisor));
		System.out.println("Remainder is :"+(num%divisor));

	}

}
