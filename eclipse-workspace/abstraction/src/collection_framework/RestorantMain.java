package collection_framework;

import java.util.Scanner;
import java.util.TreeSet;

public class RestorantMain 
	{
		public static void main(String[] args) {
			TreeSet<Restorant> tree=null;
			Scanner sc=new Scanner(System.in);
			System.out.println("1.Comparision based on Name");
			System.out.println("2.Comparision based on Location");
			System.out.println("3.Comparision based on Ratings");
			System.out.println("4.Comparision based on Restorant Type");
			System.out.println("Select one option....");
			int option=sc.nextInt();
			switch(option) {
			case 1:
				tree=new TreeSet<Restorant>(new ComparisionBasedOnName());
				break;
			case 2:
				tree=new TreeSet<Restorant>(new ComparisionBasedOnLocation());
				break;
			case 3:
				tree=new TreeSet<Restorant>(new ComparisionBasedOnRatings());
				break;
			case 4:
				tree=new TreeSet<Restorant>(new ComparisionBasedOnRestorantType());
				break;
			default:
				System.out.println("Select currect option..");
				break;
			}
			tree.add(new Restorant("Platform65", "Karimnagar", 4, "veg&nonveg"));
			tree.add(new Restorant("Krithunga", "uppal", 3.5, "veg&nonveg"));
			tree.add(new Restorant("Robo", "Siddipet", 4, "veg"));
			tree.add(new Restorant("paradise", "jbs", 3, "veg&nonveg"));
			System.out.println(tree);
			
		}
	}



