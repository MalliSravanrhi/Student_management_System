package com.object_class4;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Vechile v1 = new Vechile("car","Mrutisujiki",1000000,"petrol");
	    Vechile v2 = new Vechile("bike","yamaha",150000,"diesel");
	    System.out.println(v1.hashCode());
	    System.out.println(v2.hashCode());
	    System.out.println(v1);
	    System.out.println(v2);
	    System.out.println(v1.equals(v2));
	    
		

	}

}
