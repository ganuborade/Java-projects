package com.HashMap;

import java.util.HashMap;

public class ReapetCount
{
	public static void main(String[] args) 
	{
		String s="Java is easy and Java is powerfull and Java is popular";
		
		HashMap<String,Integer> map=new HashMap<String,Integer> ();
		
		String [] arr=s.split(" ");
		for(int i=0;i<arr.length;i++)
		{
			if(!map.containsKey(arr[i]))
			{
				map.put(arr[i], 1);
			}
			else
			{
				map.put(arr[i], map.get(arr[i])+1);
			}
		}
		
		
		System.out.println(map);
	}

}
