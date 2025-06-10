package com.map_hierarchy;


import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class EmployeeMain 
{
	public static void main(String[] args)
	
	{
		Scanner sc = new Scanner(System.in);
		List<Employee> list = new ListUtil<Employee>().chooseListTpye();
		list.add(new Employee(1000,"Sravanthi",21,400000.00));
		list.add(new Employee(1003,"Surekha",19,500000.00));
		list.add(new Employee(1002,"Charan",17,600000.00));
		
		for(Employee e: list)
		{
			System.out.println(e);
		}
		
		System.out.println(("\n.....Sorting based on Employee ID.....\n"));
		Collections.sort(list);
		for(Employee e: list)
		{
			System.out.println(e);
		}
		
		
	}

}
