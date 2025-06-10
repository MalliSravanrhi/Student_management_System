package standard_programs;

import java.util.Scanner;

public class AreaOfCircle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the radius");
		double r = sc.nextDouble();
		double pie = 3.14;
		sc.close();
		System.out.println("the area of circle is"+(pie*r*r));
		

	}

}
