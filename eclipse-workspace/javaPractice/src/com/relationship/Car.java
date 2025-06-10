package com.relationship;

//composition
public class Car 
{
	String name;
	String brand;
	double price;
	Engine engine;
	
	public Car(String name,String brand,double price)
	{
		this.name = name;
		this.brand = brand;
		this.price = price;
	}
	Light light;
	
	public Car(String name,String brand,double price,Light light)
	{
		this.name = name;
		this.brand = brand;
		this.price = price;
		this.light = light;
	}
	
	

	public void startCar()
	{
		System.out.println("starts the car");
	}
	public void stopCar()
	{
		System.out.println("stop the car");
	}
}
	

