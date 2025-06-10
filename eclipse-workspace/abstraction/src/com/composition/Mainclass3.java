package com.composition;


public class Mainclass3 {
	 public static  void main(String[] args) 
		{
			Car c1 = new Car("Sedan","V6 Engine");//composition[NO light
			c1.startCar();
			c1.turnOnLight();
			c1.stopCar();
		
		
			Light l = new Light("white");
		
			Car c2 = new Car("SUV","V8 Engine",l);//Aggregation[WITH light
			c2.startCar();
			c2.turnOnLight();
			c2.stopCar();
		}
	}

	


