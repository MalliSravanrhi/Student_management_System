package collection_framework;

import java.util.List;
import java.util.Scanner;

public class EmployeeNewMain
{
          public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			List<EmployeeNew> list= EmployeeListUtil.chooseListType();
			while(true) {
				System.out.println("1.Add an Employee");
				System.out.println("Queries");
				System.out.println("2.Display all the details of Employee whose salary is greater than 10,000");
				System.out.println("3.Display all the employee names whose age is ranging between 25 to 32");
				boolean isPresent=false;
				int option=sc.nextInt();
				switch(option) {
				case 1:
					System.out.println("Enter Employee id:");
					int id=sc.nextInt();
					sc.nextLine();
					System.out.println("Enter employee name: ");
					String name=sc.nextLine();
					System.out.println("Enter Employee age: ");
					int age=sc.nextInt();
					System.out.println("Enter employee salary: ");
					double sal=sc.nextDouble();
					list.add(new EmployeeNew(id, name, age, sal));
					System.out.println("Added Successfully.....");
					break;
				
				case 2:
					isPresent=false;
					for(EmployeeNew e:list) {
						if(e.getSalary()>10000)
						{
							isPresent=true;
							System.out.println(e);
						}
					}
					if(!isPresent) {
						System.out.println("No employee having salary greater than 10,000");
					}
					break;
				case 3:
					for(EmployeeNew e:list) {
						if(e.getAge()>=25 && e.getAge()<=32){
							isPresent=true;
							System.out.println(e.getName());
						}
					}
					if(!isPresent) {
						System.out.println("Employee age is not in range of 25 to 32");
					}
					break;
			}
			System.out.println("Do you want to contine...y/n");
			char con=sc.next().charAt(0);
			if(con=='n') {
				break;
			}
		}
	}
	}


