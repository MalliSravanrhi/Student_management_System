package com.object_class1;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mobile m1 = new Mobile ( "REALME","SKYBLUE",15000,"NARZO");
		Mobile m2 = new Mobile ("REDME","PALEPINK",25000,"13PRO");
		Mobile m3 = new Mobile ("APPLE","WHITE",55000,"PROMAX" );
		
		System.err.println("Details of the first mobile");
		System.out.println(m1);
		System.err.println("Details of the third mobile");
		System.out.println(m3);

	}

}
