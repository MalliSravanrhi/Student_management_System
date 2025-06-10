package com.object_class2;

public class Student {
	int id;
	String name;
	int age;
	public Student(int id,String name,int age)
	{
		this.id = id;
		this.name = name;
		this.age = age;
	}
	@Override
	public String toString()
	{
		return this.id+""+this.name+""+this.age;
	}
	@Override
	public boolean equals(Object obj)
	{
		Student s = (Student) obj;
		return this.id == s.id && this.age == s.age;
	}
	
		
	}


