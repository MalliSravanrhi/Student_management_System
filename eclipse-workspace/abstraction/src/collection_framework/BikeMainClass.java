package collection_framework;


import java.util.PriorityQueue;
import java.util.Scanner;

public class BikeMainClass {
	public static void main(String[] args)
	{
		
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			PriorityQueue<Bike> pq = null;
			System.out.println("1.filter based on brand");
			System.out.println("2.filter based on color");
			System.out.println("3.filter based on price");
			System.out.println("4.filter based on enginetype");
			System.out.println("5.filter based on model");
			System.out.println("enter your choice");
			int choice = sc.nextInt();
			switch(choice)
			{
			case 1:
				pq = new PriorityQueue<Bike>(new FilterBasedOnBrand());
				break;
			case 2:
				pq = new PriorityQueue<Bike>(new FilterBasedOnColor());
				break;
			case 3:
				pq = new PriorityQueue<Bike>(new FilterBasedOnPrice());
				break;
			case 4:
				pq = new PriorityQueue<Bike>(new FilterBasedOnEngineType());
				break;
			case 5:
				pq = new PriorityQueue<Bike>(new FilterBasedOnModel());
				break;
				
			}
			 pq.add(new Bike("Royal Enfield","black",200000,"350cc","2024"));
			 pq.add(new Bike("Jawa","silver",250000,"300cc","2022"));
			 pq.add(new Bike("Pulsar","blue",150000,"150cc","2020"));
			 pq.add(new Bike("TVS Excel","green",100000,"100cc","1998"));
			 pq.add(new Bike("RX 100","red",300000,"100cc","2008"));
			 
			 System.out.println(pq);
		
			
		}
		
		
		 
	
		 
		
		 
	}

}
