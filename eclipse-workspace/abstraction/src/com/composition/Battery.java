package com.composition;

public class Battery 
{
	String brand;
	double capacity;
	
	public Battery(String brand, double capacity)
	{
		this.brand = brand;
		this.capacity = capacity;
	}
	public void batterybrand()
	{
		System.out.println("Battery brand is " + brand);
	}
	public void capacity()
	{
		System.out.println("The battery capacity is "+capacity+ "mAh");
	}

}
