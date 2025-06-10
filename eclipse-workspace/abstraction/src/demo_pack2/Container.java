package demo_pack2;

import java.util.Iterator;

public class Container <T>
{
	private T [] arr = (T[]) new Object[5];//Integer
	private int index = 0;
	public void add(T element)//int
	{
		if(index==arr.length)
		{
		grow();
		}
	
	arr[index] = element;
	index++;
	}
	private void grow()
	{
		T [] newArr = (T[])new Object[arr.length+3];//Integer
		for(int i=0;i<=arr.length-1;i++)
		{
			newArr[i] = arr[i];
		}
		arr = newArr;
	}
	//size
	public int size()
	{
		int count = 0;
		for(int i = 0;i<=arr.length-1;i++)
		{
			count++;
			
		}
		return count;
	}
	//search
	public int get(int index)
	{
		return arr[index];
		
	}
	
	//update
	public viod set(int index)
	//remove
	public void remove(int index) {
		if(index<=arr.length-1) {
		for(int i=index;i<arr.length-1;i++) {
			arr[i]=arr[i+1];
		}
		arr[arr.length-1]=0;
		int[] newArr=new int[arr.length-1];
		for (int i = 0; i < newArr.length; i++) {
			newArr[i]=arr[i];
		}
		
	}
		else {
			System.out.println("Enter currect index");
		}
	}


}
