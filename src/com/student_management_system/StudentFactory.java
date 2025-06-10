package com.student_management_system;

import java.util.ArrayList;

import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class StudentFactory
{
	Scanner sc = new Scanner(System.in);
	private List<Student> list = new ArrayList<Student>();
	public void login()
	{
		System.out.println("Enter the 10 digit Mobile Number...");
		long MobileNumber = sc.nextLong();
		boolean status = false;
		if(MobileNumber>600000001 && MobileNumber<999999991)
		{
			int generatedOTP = generateOTP();
			System.out.println("Your OTP : " +generatedOTP);
			System.out.println("Enter the OTP");
			int enteredOTP = sc.nextInt();
			if(enteredOTP==generatedOTP)
			{
				System.out.println("Login Successful..👍👍👍");
				status = true;
			}
			else
			{
				System.out.println("Invalid OTP..");
				System.out.println("Please Try Again...");
			}
		}
		else
		{
			System.out.println("OInvalid Mobile Number..");
			System.out.println("Mobile Number must have 10 digits");
		}
	}
	public int generateOTP()
	{
		Random random = new Random();
		int otp = random.nextInt(1000,9999);
		return otp;
	}
	public int menu()
	{
		System.out.println("1. Add a Student");
		System.out.println("2. Remove Student");
		System.out.println("3. Update the Student Details");
		System.out.println("4. Display all Students");
		System.out.println("5. Search a Student");
		System.out.println("6. Exit");
		int choice = sc.nextInt();
		return choice;
	}
		
		public void addStudent()
		{
			System.out.println("Enter the student name");
			String name = sc.next();
			System.out.println("Enter the student id");
			int id = sc.nextInt();
			System.out.println("Enter the student age");
			int age = sc.nextInt();
			System.out.println("Enter the student Department");
			String department = sc.next();
			System.out.println("Enter the student name");
			long Mobile_Number = sc.nextLong();
			list.add(new Student(name,id,age,department,Mobile_Number));
			System.out.println("Added Student Successfully...👍👍👍");
			
	    }
		public void displayStudent()
		{
			for(Student student : list) {
				System.out.println(student);
			}
		}
		public void removeStudent()
		{
			
			System.out.println("Enter the Student name");
			String name = sc.next();
			
			Iterator<Student> studentIterator = list.iterator();
			boolean status  =false;
			while(studentIterator.hasNext())
			{
				Student student  = studentIterator.next();
				if(student.getName().equalsIgnoreCase(name))
				{
					studentIterator.remove();
					status = true;
					break;
				}
			}
			if(status)
			{
				System.out.println("Student remove Successfully");
			}
			else
			{
				System.out.println("Student not found for the entered detials..");
			}
			
		}
		public void updateStudentMobileNumber()
		{
			System.out.println("Enter the Student name");
			String name = sc.next();
			
			boolean status = false;
			
			for(Student student : list)
			{
				if(student.getName().equalsIgnoreCase(name))
				{
					System.out.println("Student Present");
					System.out.println("Enter new age");
					int newAge = sc.nextInt();
					student.setStudent(newAge);
					status  =true;
					System.out.println("Student age updated Successfully");
					System.out.println(student);
					break;
				}
			}
			if(!status)
			{
				System.out.println("Student not found for the enterd details...");
			}
			
		
			
		}
		public void searchStudent()
		{
			
			System.out.println("Enter the Student name");
			String name = sc.next();
			
			Iterator<Student> studentIterator = list.iterator();
			boolean status  =false;
			for(Student student : list)
			{
				if(student.getName().equalsIgnoreCase(name))
				{
					System.out.println("student present");
					status = true;
					System.out.println(student);
					break;
				}
			}
			
			if(!status)
			{
				System.out.println("student not found for the entrd details");
			}
			
			
		}
		public void animateString(String string) throws InterruptedException
		{
			for(int i = 0;i<string.length();i++)
			{
				System.out.print("\u001B[32m"+string.charAt(i)+"");
				Thread.sleep(100);
			}
			System.out.println();
		
			
		}
		
		

}
