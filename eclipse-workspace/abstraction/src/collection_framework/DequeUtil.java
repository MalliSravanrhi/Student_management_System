package collection_framework;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class DequeUtil<T> 
{
	public Deque<T> chooseDequeTpye()
	{
		Scanner sc = new Scanner(System.in);
		Deque<T> dq = null;
		System.out.println("enter 1 for ArrayList");
		System.out.println("enter 2 for ArrayDeque");
		System.out.println("enter your choice");
		int choice = sc.nextInt();
		if(choice==1)
			dq = new LinkedList<T>();
		else if(choice==2)
			dq = new ArrayDeque<T>();
		
		return dq;
		

	}

}
