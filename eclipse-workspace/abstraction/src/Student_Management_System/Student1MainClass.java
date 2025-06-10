package Student_Management_System;

import java.util.List;

import java.util.ArrayList;
import java.util.Vector;
import java.util.LinkedList;
import java.util.Scanner;

public class Student1MainClass {

	public static void main(String[] args) {
		List<Student1> list = null;
		Scanner sc = new Scanner(System.in);
		System.out.println("1.ArrayList");
		System.out.println("2.Vector");
		System.out.println("3.LinkedList");
		System.out.println("enter your choice");
		int choice = sc.nextInt();
		
		switch(choice)
		{
		case 1 : list = new ArrayList<Student1>();
		         break;
		case 2 : list = new Vector<Student1>();
        break;
		case 3 : list = new LinkedList<Student1>();
        break;
        default:
        	System.out.println("Invalid choice");
		}
		
		list.add(new Student1(1001,"sravanthi",21,9704248255l));
		list.add(new Student1(1002,"surekha",19,9704248256l));
		list.add(new Student1(1003,"charan",16,9959912838l));
		list.add(new Student1(1004,"nani",22,6302678802l));
		
		
		
		
		for(int i = 0;i<list.size();i++)
		{
			Student1 st = list.get(i);
			if(st.getAge()>20) {
				System.out.println(st);
			}
		}

	}

}
