package demojdbcproject.emp_driver;

import java.util.List;
import java.util.Scanner;

import EmpService.EmpService;

public class EmpDriver {

	public static void main(String[] args) {
		
				System.out.println("WELCOME TO EMPLOYE MANAGEMENT APPLICATION");

				System.out.println("MENU DETAILS:");

				System.out.println("Press 1 to register employee");
		        System.out.println("press 2 to update employe");
		        System.out.println("press 3 to delete employe");
		        System.out.println("press 4 to fetch all employe data");
		        System.out.println("press 5 to close the application");
		        Scanner sc=new Scanner(System.in);
		        System.out.println("enter your choice");
		        int choice=sc.nextInt();
		       EmpService e1=new EmpService();
		        
		        
		        
		        switch (choice) {
				case 1:
					int res=e1.save();
					if (res!=0) {
						System.out.println("data saved!!!");
					}
					else
					{
						System.out.println("data not saved");
					}
					break;
				case 2:
					int res2=e1.update();
					if(res2!=0) {
						System.out.println("data saved!!!");
						
					}
					else {
						System.out.println("data not saved");
					}
					break;
				case 3:
					int res1=e1.delete();
					
					if(res1!=0) {
						System.out.println("data deleted!!!");
					}
					else {
						System.out.println("data not deleted");
					}
					break;
				case 4:
					List<Employee> emp=e1.getAll();
					if(emp!=null) {
						for(Employee empdetails:emp) {
							System.out.println(empdetails.id+" "+empdetails.name+" "+empdetails.age+" "+empdetails.salary);
							System.out.println("=====================");
							
						}
					}
					else
					{
						System.out.println("no data is present");
					}
					break;
				
				case 5:
					boolean flag=e1.closeing();
					if (flag) {
						System.out.println("application closed");
					}
					else
					{
						System.out.println("application not closed!!!!");
					}
					break;
				default:break;

				}
		        
		        
			}
}



