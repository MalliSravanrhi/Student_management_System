package com.map_hierarchy;

import java.util.HashMap;
import java.util.Scanner;

public class MapClass 
{
    public static void main(String[] args)
    {
    	Scanner sc = new Scanner(System.in);
    	HashMap<Integer,String> hm = new HashMap<Integer,String>();
    	System.out.println("1. Add an entry");
    	System.out.println("2. Remove an entry");
    	System.out.println("3. search an Elment");
    	System.out.println("4. Display all the entries");
    	System.out.println("5.Exit");
    	int choice = sc.nextInt();
    	switch(choice)
    	{
    		case 1: System.out.println("how many elements do want to be inserted");
    		int entryCount = sc.nextInt();
    		for(int i =1;i<entryCount;i++)
    		{
    			System.out.println("Enter the entry key..(Integer type)");
    			int key = sc.nextInt();
    			System.out.println("enter the entry va;lue to associated with"+key);
    		   Stting value  = sc.nextInt();
    			map.put(key,value);
    			System.out.println(key+"="+value+"Entry added successfully");
    		}break;
    	}
    	
    }
	
	
}
