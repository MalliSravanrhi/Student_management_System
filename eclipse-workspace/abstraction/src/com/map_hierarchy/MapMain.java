package com.map_hierarchy;

import java.util.HashMap;
import java.util.Scanner;

public class MapMain 
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		HashMap<Integer, String> hm=new HashMap<Integer, String>();
		Integer key=null;
		while(true) {
			System.out.println("1. Add an Entery");
			System.out.println("2. Remove an Entry");
			System.out.println("3. Search an Entry based on key");
			System.out.println("4. Display all Entries");
			System.out.println("5. Display all Keys");
			System.out.println("6. Display all Values");
			System.out.println("7. Exit");
			System.out.println("Select one option: ");
			int option=sc.nextInt();
			switch(option) {
			case 1:
				System.out.println("How many Entries do you want to enter: ");
				int entries=sc.nextInt();
				
				for(int i=0;i<entries;i++) {
					
					String value=null;
					System.out.println("Enter the key value(Integer value) : ");
					key=sc.nextInt();
					System.out.println("Enter the  value: ");
					value=sc.next();
					hm.put(key, value);
					System.out.println("("+key+" , "+value+") added successfully");
				}
				System.out.println("Elements added Successfully....");
				break;
			case 2:
				System.out.println("Enter key of the value to be removed: ");
				key=sc.nextInt();
				if(hm.get(key)==null) {
					System.out.println("Entry not found for entered key "+key+"...\nPlease try again...");
				}
				else {
					hm.remove(key);
					System.out.println("Entry "+key+"= "+hm.get(key)+" successfully...");
				}
				break;
			case 3:
				System.out.println("Enter value of key to be search: ");
				key=sc.nextInt();
				if(hm.containsKey(key))
					System.out.println("Entry is found...."+ key+"= "+hm.get(key));
				else
					System.out.println("Entry not found for the entered key "+key
							+"\nPlease try again...");
				break;
			case 4:
				System.out.println(hm);
				break;
			case 5: System.out.println("Display all the keys ");
			          key=sc.nextInt();
			        System.out.println(hm.get(key));
				break;
			case 6: System.out.println("Display all the values ");
	                String value=sc.next();
	                System.out.println(hm.get(value));
				break;
			case 7:
				System.exit(0);
				break;
		}
	}

	}
}
