package collection_framework;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class Sravanthi {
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
		dq.addFirst(10);
		dq.addFirst(20);
		dq.addFirst(38);
		dq.addFirst(5);
		
	}
	

}

