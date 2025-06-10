package Student_Management_System;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) 
	{
	    Scanner sc=new Scanner(System.in);
		Student s=null;
		Integer choice;
		int index=0;
		Integer id;
		Long mobile_number;
		String name;
		Integer age;
		String degree;
		String stream;
		Container c=new Container();
		do
		{
		     System.out.println("Enter your choice: ");
			 System.out.println("1. Enroll a Student \n2. Remove a student"+ " \n3.Update student mobileNumber \n4.Display all students "
			 + "\n5.Exit");
			choice=sc.nextInt();
			switch(choice)
			{
				case 1:	
						System.out.println("Enter student id:");
						id=sc.nextInt();
						System.out.println("Enter mobile number: ");
						mobile_number=sc.nextLong();
						System.out.println("Enter name of Student: ");
						name=sc.next();
						System.out.println("Enter age of student: ");
						age=sc.nextInt();
						System.out.println("Enter degree of student: ");
						degree=sc.next();
						System.out.println("Enter stream of student: ");
						stream=sc.nextLine();
						s=new Student(id,mobile_number,name,age,degree,stream);
						c.add(s);
						System.out.println("Student enrolled successfully...");
						break;
				case 2:
						System.out.println("Enter id of student you want to remove: ");
						index=sc.nextInt();
						c.remove(index-1);
						System.out.println("Removed Successfully....");
						break;
				case 3:
						System.out.println("Enter id of student which you want to update: ");
						index=sc.nextInt()-1;
					    s =(Student)c.get(index);
						if(s!=null) 
						{
							System.out.println("Enter mobileNumber: ");
							mobile_number=sc.nextLong();
							s.mobile_number=mobile_number;
							System.out.println("Updated Successfully.....");
						}
						else 
						{
							throw new NoSuchElementException();
						}
						break;
			   case 4:
						System.out.println(c);
						break;
			}
		}
		while(choice!=5);
					
	}
				

}


