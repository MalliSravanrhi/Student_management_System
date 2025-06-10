package com.object_class2;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student(1001,"chenchaiah",40);
		Student s2 = new Student(1002,"venkatamma",35);
		Student s3 = new Student(1003,"surekha",19);
		Student s4 = new Student(1002,"charan",35);
		
		if(s2.equals(s4))
		{
			System.out.println("id and ages are matching");
		}
		else
		{
			System.out.println("not matching");
		}
		
		

	}

}
