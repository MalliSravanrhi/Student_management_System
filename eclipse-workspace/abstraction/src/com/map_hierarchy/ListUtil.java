package com.map_hierarchy;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.Vector;

public class ListUtil<T> 
{
	public List<T> chooseListTpye()
	{
		Scanner sc = new Scanner(System.in);
		List<T> li = null;
		System.out.println("1. ArrayList");
		System.out.println("2. Vector");
		System.out.println("3. LinkedList");
		System.out.println("enter your choice");
		int choice = sc.nextInt();
		if(choice==1)
			li = new ArrayList<T>();
		else if(choice==2)
			li = new Vector<T>();
		else if(choice==3)
		    li = new LinkedList<T>();
		
		return li;
		

	}

}
