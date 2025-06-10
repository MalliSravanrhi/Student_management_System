package collection_framework;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.Vector;

public class EmployeeListUtil 
{
	
		public static List<EmployeeNew> chooseListType(){
			List l=null;
			Scanner sc=new Scanner(System.in);
			System.out.println("1.ArrayList");
			System.out.println("2.LinkedList");
			System.out.println("3.vector");
			System.out.println("Choose one type");
			int type=sc.nextInt();
			switch(type) {
			case 1:
				l=new ArrayList<EmployeeNew>();
				break;
			case 2:
				l=new LinkedList<EmployeeNew>();
				break;
			case 3:
				l=new Vector<EmployeeNew>();
				break;
			default:
				System.out.println("Choose currect option..");
				break;
			}
			return l;
		}
	}



