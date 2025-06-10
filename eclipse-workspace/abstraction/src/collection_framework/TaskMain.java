package collection_framework;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class TaskMain 
{
	
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			Deque<Task> dq=new ArrayDeque<Task>();
			while(true) {
				System.out.println("Enter 'add' to Add Task");
				System.out.println("Enter 'remove' to Remove Task");
				System.out.println("Enter 'print' to Display All tasks");
				String uOption=sc.next();
				switch(uOption){
				case "add":
					Task t=new Task(null,null,null);
					System.out.println("Enter Task name: ");
					t.setTaskName(sc.next().toUpperCase());
					System.out.println("Enter task Duedate: ");
					t.setTaskDueDate(sc.next());
					System.out.println("Enter task DueTime: ");
					t.setTaskDueTime(sc.next());
					dq.offerLast(t);
					break;
				case "remove":
					System.out.println("Remove based on task name...");
					System.out.println("Enter task name to remove: ");
					String taskName=sc.next().toUpperCase();
					boolean isFound=false;
					for(Task tk:dq) {
						if(tk.getTaskName().equals(taskName)) {
							System.out.println(tk.toString()+"removed Successfully..");
							dq.remove(tk);
							isFound=true;
							break;
						}
					}
					if(isFound==false) {
						System.out.println("Task not found....");
					}
					break;
				case "print":
					if(!dq.isEmpty()) {
						System.out.println(dq);
					}
					else {
						System.out.println("No Tasks....");
					}
					break;
				}+
				System.out.println("Do you want to continue....y/n");
				char ch=sc.next().charAt(0);
				if(ch=='n') {
					break;
				}
			}
		}
	}


