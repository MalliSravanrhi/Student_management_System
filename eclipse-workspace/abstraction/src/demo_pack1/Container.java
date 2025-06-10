package demo_pack1;

public class Container 
{
	int [] arr = new int[5];
	int index = 0;
	public void add(int element)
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
		int [] newArr = new int[arr.length+3];
		for(int i=0;i<=arr.length-1;i++)
		{
			newArr[i] = arr[i];
		}
		arr = newArr;
	}

}
