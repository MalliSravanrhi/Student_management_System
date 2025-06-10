package com.composition;

public class Light {
	String color;

	public Light(String color) 
	{
		this.color = color;
	}
	public void turnOn()
	{
		System.out.println(color+ "light is turned on..");
	}
	public void turnOff()
	{
		System.out.println(color+ "light is turned off..");
	}
	
}


