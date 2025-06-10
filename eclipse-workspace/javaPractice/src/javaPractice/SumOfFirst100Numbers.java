package javaPractice;

import java.util.Scanner;
public class SumOfFirst100Numbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int sum = 0;
		for(int i =1;i<=100;i++)
		{
			sum = sum+i;
		}
		System.out.println("the sum of 100 numbers is :"+sum);

	}

}
