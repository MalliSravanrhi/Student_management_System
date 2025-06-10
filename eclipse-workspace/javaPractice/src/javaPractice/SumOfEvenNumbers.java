package javaPractice;

import java.util.Scanner;
public class SumOfEvenNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int sum = 0;
		for(int i=1;i<=10;i++)
		{
			if(i%2==0)
			{
				sum = sum+i;
			}
		}
		System.out.println("the average of 1 to 10 even numbers is :"+sum);

	}

}
