package com.userdefinedException;

import java.util.Scanner; 

public class Runner {

	public Runner(String name, int i, int j)
	{
		// TODO Auto-generated constructor stub
	    Scanner sc = new Scanner(System.in); 
		System.out.println("Enter the Runner Name...."); 
		String name1 = sc.next(); 
		System.out.println("Enter the Jersey Number...."); 
		int jn = sc.nextInt(); 
		System.out.println("Enter the speed...."); 
		int speed = sc.nextInt(); 
		Runner r1=new Runner(name1,jn,speed); 
		display(); 
		
	}

	private void display() {
		// TODO Auto-generated method stub
		
	}
}
		
	
	


