package collection_framework;


import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Vector;

import java.util.LinkedList;

public class EmployeeMainClass {
	public static void main(String[] args) {
		List<Employee> list = null;
		Scanner sc = new Scanner(System.in);
		System.out.println("enter one choice");
		System.out.println("1. ArrayList");
		System.out.println("2. Vector");
		System.out.println("3. LinkedList");
		int choice = sc.nextInt();
		
		if(choice==1)
		{
			list = new ArrayList<Employee>();
		}
		else if(choice==2)
		{
			list = new Vector<Employee>();
		
		}
		else if(choice==3)
		{
			list = new LinkedList<Employee>();
		}
		else
		{
			System.out.println("Invalid choice.. please choose valid choice");
		}
		System.out.println(" ");
		
		list.add(new Employee(1000,"venkata chaitanya",22,30000.00));
		list.add(new Employee(1001,"Lakshmi Prasanna",23,25000.00));
		list.add(new Employee(1002,"Arif",23,24000.00));
		list.add(new Employee(1003,"chaitanya Lakshmi",22,10000.00));
		
		for(int i = 0;i<list.size();i++)
		{
			Employee emp = list.get(i);
			if(emp.getEmp_sal()>=10000 && emp.getEmp_sal()<=25999)
			{
				System.out.println(emp);
				
			}
		}
		
		for(int i = 0;i<list.size();i++)
		{
			Employee emp = list.get(i);
			if(emp.getEmp_age()>22 && emp.getEmp_sal()==30000)
			{
				System.out.println(emp);
			}
		}
		
	}

}
