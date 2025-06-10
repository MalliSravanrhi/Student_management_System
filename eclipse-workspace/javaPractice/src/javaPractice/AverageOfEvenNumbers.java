package javaPractice;

import java.util.Scanner;
public class AverageOfEvenNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
		int count = 0;
		int sum = 0;
		for(int i=1;i<=10;i++)
		{
			if(i%2==0)
			{
				sum = sum+i;
				count++;
			}
		}
		System.out.println("the average of even numbers is :"+(sum/count));

	}

}
