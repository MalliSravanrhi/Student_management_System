package com.object_class;

public class MainClass {

	public static void main(String[] args) {
		Employee e1 = new Employee(1000,"chenchaiah",40,100000);
		Employee e2 = new Employee(1001,"venkatamma",35,80000);
		Employee e3 = new Employee(1002,"charan",18,60000);
		Employee e4 = new Employee(1003,"surekha",20,40000);
		
		System.err.println("Detailas od second Employee");
		System.out.println(e2);
		System.err.println("Detailas od fourth Employee");
		System.out.println(e4);

	}

}
