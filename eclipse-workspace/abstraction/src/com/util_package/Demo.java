package com.util_package;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Vector;
import java.util.LinkedList;

public class Demo<T> {
	public static void main(String[] args) {

			        Scanner scanner = new Scanner(System.in);

			        // Menu for user to select the list type
			        System.out.println("Select the type of list to use:");
			        System.out.println("1. ArrayList");
			        System.out.println("2. Vector");
			        System.out.println("3. LinkedList");
			        System.out.print("Enter your choice (1/2/3): ");
			        int choice = scanner.nextInt();
			        
			        List<String> list;
			        
			        switch (choice) {
			            case 1:
			                list = new ArrayList<>();
			                System.out.println("Using ArrayList...");
			                break;
			            case 2:
			                list = new Vector<>();
			                System.out.println("Using Vector...");
			                break;
			            case 3:
			                list = new LinkedList<>();
			                System.out.println("Using LinkedList...");
			                break;
			            default:
			                System.out.println("Invalid choice! Defaulting to ArrayList.");
			                list = new ArrayList<>();
			        }
			        list.add("10");
			        list.add("20");
			        list.add("30");

			        System.out.println("Display the Elements:");
			        for (String Elements : list)
			        {
			            System.out.println(Elements);
			        }

	}
		}
		




