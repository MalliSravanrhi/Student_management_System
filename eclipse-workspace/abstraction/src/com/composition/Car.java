 package com.composition;

public class Car {

	Engine e;//composition
	Light l;//Aggregation
	public Car(String type, String engineModel)
	{
		this.e = new Engine(engineModel);
	}
	public Car(String type, String engineModel, Light l)
	{
		this.e = new Engine(engineModel);
		this.l=l;
	}
	
	public void startCar()
	{
		System.out.println("Starting the car...");
        	e.startEngine();
    
	}
	public void stopCar()
	{
		System.out.println("Stopping the car...");
       		 e.stopEngine();

	}
	public void turnOnLight()
	{
		if(l!=null)
		{
			l.turnOn();
		}
       		 else 
        	{
            		System.out.println("No light installed.");
        	}
	}
	public void turnOffLight()
	{
		if(l!=null)
		{
			l.turnOff();
		}
        	else
         	{
            		System.out.println("No light installed.");
        	}
	}
	
	
}

