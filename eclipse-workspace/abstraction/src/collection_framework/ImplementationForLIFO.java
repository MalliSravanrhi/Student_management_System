package collection_framework;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

public class ImplementationForLIFO {

	public static void implementationForLIFO(Deque<Integer> dq) {
		
			
				Scanner sc=new Scanner(System.in);
				int option=0;
				do {
					
					System.out.println("1.Insertion");
					System.out.println("2.Deletion");
					System.out.println("3.printing");
					System.out.println("4.exit");
					System.out.println("Select your option:");
					option =sc.nextInt();
					switch(option) {
					case 1:
						System.out.println("Enter the element to add:");
						dq.addLast(sc.nextInt());
						break;
					case 2:
						dq.removeFirst();
						break;
					case 3:
						if(dq.isEmpty()) {
							System.out.println("Empty.....");
						}
						else {
							System.out.println(dq);
						}
						break;
					}
				}while(option!=4);
			}
		
		
	}


