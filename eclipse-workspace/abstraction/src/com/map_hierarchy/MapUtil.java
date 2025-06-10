package com.map_hierarchy;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class MapUtil<T1,T2> 
{
	public Map<T1,T2> ChooseMapType()
	{
		Scanner sc = new Scanner(System.in);
		Map<T1,T2> map = null;
		System.out.println("Select one option");
		System.out.println("1. HashMap");
		System.out.println("2. LinkedHashMap");
		int choice = sc.nextInt();
		if(choice==1)
		{
			map = new HashMap<T1,T2>();
		}
		else if(choice==2)
		{
			map  = new LinkedHashMap<T1,T2>();
		}
		return map;
	}

}
