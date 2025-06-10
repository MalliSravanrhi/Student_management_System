package collection_framework;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class SetUtil 
{
	public <Pen> Set<T>  chooseSetType() 
	{
		Set<Pen> set = null;
		Scanner sc = new Scanner(System.in);
		System.out.println("1.HashSet");
		System.out.println("2.LinkedHashSet");
		System.out.println("3.TreeSet");
		System.out.println("chooose anyn option");
		int choice = sc.nextInt();
		
		if(choice==1)
		{
			set = new HashSet<Pen>();
		}
		else if(choice==2)
		{
			set = new LinkedHashSet<Pen>();
		}
		else if(choice==3)
		{
			System.out.println("1.store the elements based on brand");
			System.out.println("2.store the elements based on colour");
			System.out.println("3.store the elements based on cost");
			System.out.println("4.store the elements based on type");
			int option = sc.nextInt();
			switch(option)
			{
			case 1:
				CompareBasedOnBrand brand = new CompareBasedOnBrand();
				set = new TreeSet<Pen>(brand);
				break;
			case 2:
				CompareBasedOnColor color = new CompareBasedOnColor();
				set = new TreeSet<Pen>(color);
				break;
			case 3:
				CompareBasedOnCost cost = new CompareBasedOnBrand();
				set = new TreeSet<Pen>(cost);
				break;
			case 4:
				CompareBasedOnType type = new CompareBasedOnBrand();
				set = new TreeSet<Pen>(type);
				break;
			}
			
		}
		return set;
	}

}
