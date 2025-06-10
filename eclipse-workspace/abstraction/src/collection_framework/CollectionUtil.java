package collection_framework;

import java.util.ArrayDeque;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.util.TreeSet;
import java.util.Vector;

public class CollectionUtil 
{
	
		public static <T> Collection<T> chooseCollectionType(){
		Collection c = null;
		Scanner sc = new Scanner(System.in);
		System.out.println("1. ArrayList");
		System.out.println("2. LinkedList");
		System.out.println("3. Vector");
		System.out.println("4. Priority Queue");
		System.out.println("4. Priority Queue");
		System.out.println("5. ArrayList");
		System.out.println("6. Hashset");
		System.out.println("7. Linked hashset");
		System.out.println("8. Tree set");
		int choice = sc.nextInt();
		switch(choice) {
		case 1: c = new ArrayList<T>();
		break;
		case 2: c = new LinkedList<T>();
        break;
		case 3: c = new Vector<T>();
        break;
		case 4: c = new PriorityQueue<T>();
        break;
		case 5: c = new ArrayDeque<T>();
        break;
		case 6: c = new HashSet<T>();
        break;
		case 7: c = new LinkedHashSet<T>();
		break;
		case 8: c = new TreeSet<T>();
		break;
		}
		return c;
	}
       public int chooseTypeOfOperation()
       {
    	   Scanner sc = new Scanner(System.in);
    	   System.out.println("1.Add an Element");
    	   System.out.println("2. Remove an Element");
    	   System.out.println("3. Display all the Elements");
    	   System.out.println("4. search an Element");
    	   System.out.println("5. check no.of elements present");
    	   System.out.println("6. check collection is empty or not");
    	   System.out.println("7. clear the elements");
    	   System.out.println("8.convert into an Array");
    	   int option = sc.nextInt();
		return option;
       }

		
}


