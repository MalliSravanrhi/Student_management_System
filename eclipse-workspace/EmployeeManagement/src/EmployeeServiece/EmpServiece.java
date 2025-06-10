package EmployeeServiece;

public class EmpServiece {
	this is driverrr



	package EmpDriver;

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

}
