package com.object_class3;

public class Patient {
	int id;
	String name;
	int age;
	String disease;
	
	public Patient(int id,String name,int age,String disease)
	{
		this.id = id;
		this.name = name;
		this.age = age;
		this.disease = disease;
	}
	@Override
	public String toString()
	{
		return this.id+""+this.name+""+this.age+""+this.disease;
	}
	@Override
	public boolean equals(Object obj)
	{
		Patient p = (Patient) obj;
		return this.id == p.id && this.age == p.age && this.disease.equals(p.disease);
	}

}
