package com.student_management_system;

public class Student 
{
	private String name;
	private int id ;
	private int age;
	private String department;
	private double Mobile_Number;
	public Student(String name, int id, int age, String department, double mobile_Number) {
		super();
		this.name = name;
		this.id = id;
		this.age = age;
		this.department = department;
		this.Mobile_Number = mobile_Number;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", id=" + id + ", age=" + age + ", department=" + department
				+ ", Mobile_Number=" + Mobile_Number + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public double getMobile_Number() {
		return Mobile_Number;
	}
	public void setMobile_Number(double mobile_Number) {
		Mobile_Number = mobile_Number;
	}
	public int getId() {
		return id;
	}
	public void setStudent(int newAge) {
		// TODO Auto-generated method stub
		
	}
	public static boolean login() {
		// TODO Auto-generated method stub
		return false;
	}
	public static int menu() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	
	

}
