package com.composition;

public class Engine {
	String model;

	public Engine(String model) 
	{
		this.model = model;
	}
	
	public void startEngine()
	{
		System.out.println("Engine"+model+"is starting...");
	}
	public void stopEngine()
	{
		System.out.println("Engine"+model+"is stoping...");
	}
	
}
