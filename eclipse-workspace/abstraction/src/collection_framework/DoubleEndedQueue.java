package collection_framework;

import java.util.Deque;

import java.util.Scanner;

public class DoubleEndedQueue {
	
	public static void main(String[] args) {
		Deque<Integer> dq =  new DequeUtil<Integer>().chooseDequeTpye();
		Scanner sc = new Scanner (System.in);
		
		
				System.out.println("Enter 1 for implement LIFO/FILO..");
				System.out.println("Enter 2 for implement FIFO/LILO..");
				System.out.println("Select your choice....");
				int choice=sc.nextInt();
//				if(choice==1) {
//					ImplementationForLIFO.implementationForLIFO(dq);
//				}
//				else if(choice==2) {
//					ImplementationForFIFO.implementationForFIFO(dq);
//					}
//				}
				
				while(true)
				{
					System.out.println("enter 'add' to add an element");
					System.out.println("enter 'remove' to remove an element");
					System.out.println("enter 'print' to display the element");
					String option = sc.next();
					switch(option)
					{
					case "add":
						System.out.println("enter the element");
						int ele = sc.nextInt();
						dq.addLast(ele);
						break;
					}
				}

	}
	}


