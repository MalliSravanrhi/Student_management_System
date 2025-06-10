package javaPractice;
import java.util.Scanner;
public class AverageOfNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		int sum = 0;
		for(int i =1;i<=10;i++)
		{
			sum = sum+i;
		
		}
		System.out.println("average is :"+(sum/10));
		

	}

}
