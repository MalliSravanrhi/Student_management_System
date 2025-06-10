package exception_handling.demopack3;

import java.util.Scanner;

public class SIOFBE {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the String");
		String st = sc.next();
		System.out.println("enter the index value");
		int index = sc.nextInt();
		System.out.println("the character at index" + index +" is "+ st.charAt(index));
	}
    
}
