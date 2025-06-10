package com.object_class1;

public class Mobile
	
	{
	 String brand;
	 String colour;
	 double price;
	 String model;
	 
	 public Mobile(String brand, String colour,double price,String model)
	 {
		 this.brand =brand;
		 this.colour = colour;
		 this.price = price;
		 this.model = model;
		   
	 }
	 @Override
	  public String toString()
	{
		return this.brand + " " +this.colour + " " +this.price + " " + this.model;
	}	
}
	