package javaPractice;

public class FibonaccieSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 1;
		int b = 1;
		int sum = 1;
		for(int i = 1;i<=10;i++)
		{
			System.out.println(sum);
			a = b;
			b = sum;
			sum = a+b;
		}

	}

}
