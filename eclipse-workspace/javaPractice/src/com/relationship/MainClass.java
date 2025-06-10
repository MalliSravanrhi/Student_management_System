package com.relationship;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Car c1 = new Car("honda","honda motor",2000000);
		c1.startCar();
		c1.stopCar();
		c1.engine.engineStarts();
		c1.engine.engineStops();
		
		Light light = new Light();
		Car c2 = new Car("maruti suzuki","suziki motor corporation",1000000,light);
		c2.startCar();
		c2.stopCar();
		c2.light.lightON();
		c2.light.lightOFF();
	}

}
