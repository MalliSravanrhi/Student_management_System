package com.student_management_system;

public class Student_Management_System
{
	public static void mani(String[] args)
	{
		StudentFactory  studentfactory = new StudentFactory();
		
		System.out.println("Welcome to Student management Stsyem ");
		System.out.println("Login to the Application");
		boolean status = Student.login();
		if(status) {
			while(true)
			{
				int option = Student.menu();
				switch(option)
				{
				case 1:{studentfactory.addStudent();}break;
				case 2:{studentfactory.removeStudent();}break;
				case 3:{studentfactory.updateStudentMobileNumber();}break;
				case 4:{System.out.println();}break;
				case 5:{studentfactory.searchStudent();}break;
				case 6:{System.exit(0);}break;
				}
			}
		}
		
		
		
	}

}
