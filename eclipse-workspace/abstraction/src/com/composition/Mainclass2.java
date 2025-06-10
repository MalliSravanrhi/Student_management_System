package com.composition;

public class Mainclass2 
{
	public static void main(String[] args) 
	{
		Mobile m1 = new Mobile("VivoT2X","blue","Desay Battery",3000);

		m1.b.batterybrand();
		m1.b.capacity();
		m1.powerOn();
		m1.game();
		m1.powerOff();
		
		Sim sim = new Sim();
		Mobile m2 = new Mobile("Redmi","gray","ATL Battery",4000,sim);
		
		m2.sim.activate();
		m2.b.batterybrand();
		m2.b.capacity();
		m2.powerOn();
		m2.game();
		m2.powerOff();
		m2.sim.deActivate();
		
	}


	}




