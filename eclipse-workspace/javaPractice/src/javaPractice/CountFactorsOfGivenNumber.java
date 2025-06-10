package javaPractice;
import java.util.Scanner;
public class CountFactorsOfGivenNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter a number");
		int num = sc.nextInt();
		int count = 0;
		for(int i = 1;i<=num;i++)
		{
			if(num%i==0) 
			{
				count++;
			}
		
		}
		System.out.println(count);
		
		

	}

}
