package collection_framework;

import java.util.Scanner;
import java.util.LinkedList;
import java.util.ArrayDeque;
import java.util.Deque;

public class Example {
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		Deque<Integer> dq = null;
		System.out.println("enter 1 for ArrayList");
		System.out.println("enter 2 for ArrayDeque");
		System.out.println("enter your choice");
		int choice = sc.nextInt();
		if(choice==1)
			dq = new LinkedList<Integer>();
		else if(choice==2)
			dq = new ArrayDeque<Integer>();
		while(true)
		{
			System.out.println("enter 'add' an element");
			System.out.println("enter to display all the elements");
			int option = sc.nextInt();
			if(option.equalsIgnoreCase("add"))
			{
			
			
		    }
		
		
	}

}
