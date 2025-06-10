package string_methods;

import java.util.Arrays;

public class SplitMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "mallisravanthi2020@gmail.com";
		System.out.println(s.split("@"));//complete information
		
		String a [] = s.split("@");
		System.out.println(Arrays.toString(a));
		System.out.println(a[0]);
		System.out.println(a[1]);
		
		//ex1
				String amount = "$37,78,90";
				System.out.println(amount.replace("$","" ).replace(",", ""));
				
		//ex2
				String s1 = "Sravanthi@gmail,com";
				String a1 [] = s1.split("@");
				System.out.println(Arrays.toString(a1));
				
				String a2[] = a1[1].split(",");
				System.out.println(Arrays.toString(a2));
				System.out.println(a1[0]);
				System.out.println(a2[0]);
				System.out.println(a2[1]);
				
		//ex3
				String s3 = "anc 123 !@#";
				String arr[] = s3.split(" ");
				System.out.println(Arrays.toString(arr));
				
		//ex4
				String s4 = "sri ram";
				System.out.println(s4.replace('s', 'S').contains("Sri"));
				System.out.println(s4.toUpperCase().contains("SRI"));
		

	}

}
