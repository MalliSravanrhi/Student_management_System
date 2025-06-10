package Student_Management_System;


import java.util.NoSuchElementException;
import java.util.Scanner;

public class Container<T> {
			private T[] arr=(T[]) new Object[5];
			int index;
			public void add(T element) {
				if(index==arr.length) {
					grow();
				}
				arr[index]=element;
				index++;
			}
			public void grow() {
				T[] newArr=(T[]) new Object[arr.length+3];
				for(int i=0;i<arr.length;i++) {
					newArr[i]=arr[i];
				}
				arr=newArr;
			}
			@Override
			public String toString() {
				String s="";
				if(size()==0) {
					s= "No Data...";
				}
				for(int i=0;i<arr.length;i++) {
					if(i<arr.length-1 && arr[i]!=null) {
						s+=arr[i]+" ";
						}
					else if(arr[i]!=null){
							s+=arr[i];
						}
					}
				return s;
			}
			//size
			public int size() {
				int count=0;
				for(int i=0;i<arr.length;i++) {
					if(arr[i]!=null) {
						count++;
					}
				}
				return count;
			}
			//Retrieve
			public T get(int index) 
			{
				if(index<arr.length)
				{
				 return arr[index];
				}
				else 
				{
					throw new NoSuchElementException();
				}
			}
			//update
			public void set(int index,T ele) {
				if(index<size() && arr[index]!=null) {
					arr[index]=ele;
				}
				else {
					throw new NoSuchElementException();
				}
			}
			//remove
			public T remove(int index) {
				T ele=null;
				if(index<size()) {
					if(arr[index]!=null) {
						ele=arr[index];
						for(int i=index;i<arr.length-2;i++) {
							arr[i]=arr[i+1];
						}
					}
					arr[arr.length-1]=null;
				}
				else 
				{
					System.out.println("No students...");
				}
				return ele;
			}

		}



