package com.HashMap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class GroupAllNumberByReminder 
{
	public static void main(String[] args) 
	{
		int arr[]= {1,2,3,4,5,6,7};
		
		HashMap<Integer,List<Integer>> map=new HashMap<Integer,List<Integer>>();
		
		for(int e: arr)
		{
			if(!map.containsKey(e%3))
			{
				ArrayList<Integer>list= new ArrayList<Integer>();
				list.add(e);
				map.put(e%3, list);
			}
			else
			{
				map.get(e%3).add(e);
			}
		}
		
		System.out.println(map);
		
	}

}
