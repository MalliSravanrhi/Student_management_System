package com.composition;

public class Mobile
{
	String brand;
	String color;
	Battery b;//Composition
	
	Sim sim;//aggregation

	public Mobile(String brand, String color, String batterybrand, double capacity)//without sim --->composition
	{
		this.brand = brand;
		this.color = color;
		this.b= new Battery(batterybrand, capacity);
	}
	public Mobile(String brand, String color, String batterybrand, double capacity,Sim sim)//With sim---->aggregation
	{
		this.brand = brand;
		this.color = color;
		this.b = new Battery(batterybrand, capacity);
		this.sim = sim;
	}
	
	public void powerOn()
	{
		System.out.println("Mobile powerOn");
	}
	public void game()
	{
		System.out.println("Playing games...");
	}
	public void powerOff()
	{
		System.out.println("Mobile powerOff");
	}
}

		

	



