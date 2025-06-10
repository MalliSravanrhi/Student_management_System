package standard_programs;

import java.util.Scanner;

public class VowelOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("enter the character");
		char c= sc.next().charAt(0);
		boolean isVowel = false;
		switch(c)
		{
		case 'a':
		case 'e':
		case 'i':
		case 'o':
		case 'u':
		case 'A':
		case 'E':
		case 'I':
		case 'O':
		case 'U': isVowel = true;
		}
		if(isVowel)
		{
			System.out.println(c+"is a vowel");
		}
		else
		{
			System.out.println(c+"is not a vowel");
		}
		

	}

}
